# Ndosi Web Test Automation (Cucumber + Selenium)

End-to-end UI tests for the Ndosi practice website, https://ndosisimplifiedautomation.vercel.app/. The tests are written as plain-English Cucumber scenarios and run with Selenium WebDriver, Java 21 and Maven.

The main journey this framework automates:

> A new user registers, the admin approves the user, the admin changes the user's role to Admin, and the new admin user logs in and sees the Admin Panel.

## Table of contents

1. [Tech stack](#1-tech-stack)
2. [Project structure](#2-project-structure)
3. [The end-to-end flow](#3-the-end-to-end-flow)
4. [Class guide](#4-class-guide)
5. [Feature files and tags](#5-feature-files-and-tags)
6. [Getting started](#6-getting-started)
7. [Configuration](#7-configuration)
8. [Optional MySQL storage](#8-optional-mysql-storage)
9. [Reports and screenshots](#9-reports-and-screenshots)
10. [CI with GitHub Actions](#10-ci-with-github-actions)
11. [Troubleshooting](#11-troubleshooting)
12. [How to add a new test](#12-how-to-add-a-new-test)
13. [Glossary](#13-glossary)

---

## 1. Tech stack

| Purpose | Tool | Version |
|---|---|---|
| Language | Java | 21 |
| Build and dependencies | Maven | 3.x |
| Browser automation | Selenium WebDriver | 4.52.0 |
| Test scenarios | Cucumber (JVM) with the JUnit Platform engine | 8.0.4 |
| Test data | JavaFaker | 1.0.2 |
| Reporting | Extent Reports Spark (extentreports-cucumber7-adapter) and the Cucumber HTML report | 1.14.0 |
| Optional database | MySQL Connector/J | 26.10.0 |
| CI | GitHub Actions | - |

---

## 2. Project structure

```
.
|-- .github/workflows/ndosiWeb-ci.yml     CI pipeline (build, then headless Chrome tests)
|-- pom.xml                               Maven dependencies and build settings
|-- README.md
`-- src/test
    |-- java
    |   |-- TestRunner/
    |   |   `-- TestRunner.java           Entry point: starts Cucumber and picks scenarios by tag
    |   |-- Steps/                        The "glue" between feature files and page classes
    |   |   |-- Base.java                 Parent of all step classes (creates pages, shares test data)
    |   |   |-- Hooks.java                Runs before and after every scenario and step
    |   |   |-- CommonSteps.java          Steps used by several features (home page, click login)
    |   |   |-- RegistrationSteps.java    Registration form steps
    |   |   |-- LoginSteps.java           Login form and dashboard checks
    |   |   |-- NewUserApprovalSteps.java Admin approves a new user
    |   |   `-- MakeUserAnAdminSteps.java Admin changes a user's role and logs out
    |   |-- Pages/                        Page Objects: one class per screen
    |   |   |-- BasePage.java             Shared helpers: waits, click, type, dropdown, alert
    |   |   |-- HomePage.java
    |   |   |-- RegistrationPage.java
    |   |   |-- LoginPage.java
    |   |   |-- DashboardPage.java
    |   |   |-- NewUserApprovalPage.java
    |   |   `-- MakeUserAnAdminPage.java
    |   |-- TestData/
    |   |   `-- UserData.java             The user created for each scenario
    |   `-- Utils/
    |       |-- BrowserFactory.java       Starts Chrome (headless or normal)
    |       |-- ConfigReader.java         Reads config.properties and config.local.properties
    |       `-- DatabaseUtils.java        Optional MySQL save and load (local runs only)
    `-- resources
        |-- Features/                     Cucumber scenarios in plain English
        |   |-- Registration.feature
        |   |-- Login.feature
        |   |-- NewUserApproval.feature
        |   `-- makeUserAnAdmin.feature
        |-- config.properties             Browser, site URL, admin test account
        |-- config.local.properties       Local database settings (never committed)
        `-- extent.properties             Extent report settings
```

---

## 3. The end-to-end flow

### 3.1 The big picture: how the layers connect

Every test passes through the same layers, from top to bottom.

```mermaid
flowchart TD
    A["TestRunner<br/>starts Cucumber and picks scenarios by tag"] --> B["Feature files<br/>plain-English scenarios"]
    B --> C["Hooks Before<br/>BrowserFactory opens Chrome<br/>UserData.random creates the test user"]
    C --> D["Step classes<br/>CommonSteps, RegistrationSteps, LoginSteps,<br/>NewUserApprovalSteps, MakeUserAnAdminSteps"]
    D --> E["Page classes<br/>one class per screen"]
    E --> F["BasePage<br/>waits, click, type, dropdown, alert"]
    F --> G["Selenium WebDriver<br/>Chrome and the Ndosi website"]
    G --> H["Hooks AfterStep<br/>screenshot after every step"]
    H --> I["Hooks After<br/>browser is closed"]
    I --> J["Reports<br/>Extent report and Cucumber HTML"]
    D -.->|"approved user saved<br/>local runs only"| K[("MySQL table")]
    K -.->|"loginFromDb scenario<br/>loads the saved user"| C
```

### 3.2 Class by class: what runs, in order

This is the order in which the classes work during one run.

1. **`TestRunner`** starts Cucumber, reads every file in `Features/`, and keeps only the scenarios that match the tag filter.
2. **`Hooks.openBrowser`** runs before each scenario. It uses **`ConfigReader`** to read the browser name and site URL, asks **`BrowserFactory`** to open Chrome on that URL, and asks **`UserData.random()`** for a brand-new test user.
3. *(Only for the `@loginFromDb` scenario)* **`Hooks.loadUserFromDb`** runs next. It asks **`DatabaseUtils`** for the latest saved user and uses that user instead of the random one.
4. For each line of the scenario, Cucumber finds the matching method in a **step class**. Every step class extends **`Base`**, which has already created all the page objects and gives access to the scenario's user and the admin account from `config.properties`.
5. The step method calls one method on a **page class**, for example `loginPage.enterUsernameOnLoginPage(...)`.
6. The page method calls a helper in **`BasePage`**, such as `click`, `enterText` or `getAlertTextAndAccept`. These helpers wait for the element before they act.
7. **`BasePage`** talks to Chrome through Selenium WebDriver, and the website reacts.
8. **`Hooks.addScreenshots`** runs after every step and attaches a screenshot to the report.
9. After the approval step, **`NewUserApprovalSteps`** calls **`DatabaseUtils.insertUser`**. This saves the user only when the database is switched on (see section 8).
10. **`Hooks.closeBrowser`** runs after each scenario and closes Chrome.
11. Cucumber writes the reports (section 9).

### 3.3 One step in detail

This is the path of a single line, `And I click login button`, through the layers.

```mermaid
sequenceDiagram
    participant F as Feature file
    participant S as CommonSteps
    participant P as HomePage
    participant B as BasePage
    participant W as Chrome
    F->>S: And I click login button
    S->>P: homePage.clickLoginButton()
    P->>B: click(loginButton)
    B->>W: wait until clickable, then click
    W-->>B: done
    B-->>P: done
    P-->>S: done
    S-->>F: step passed, Hooks takes a screenshot
```

### 3.4 The full journey (`makeUserAnAdmin.feature`)

This single feature covers the whole journey in eight phases.

```mermaid
flowchart TD
    P1["1. Registration<br/>RegistrationSteps, RegistrationPage"] --> P2["2. Admin logs in<br/>LoginSteps, LoginPage, DashboardPage"]
    P2 --> P3["3. Admin approves the new user<br/>NewUserApprovalSteps, NewUserApprovalPage"]
    P3 --> P4["4. User saved to MySQL<br/>DatabaseUtils, local runs only"]
    P4 --> P5["5. Admin changes the role to Admin<br/>MakeUserAnAdminSteps, MakeUserAnAdminPage"]
    P5 --> P6["6. Admin logs out<br/>MakeUserAnAdminSteps, MakeUserAnAdminPage"]
    P6 --> P7["7. New admin user logs in<br/>LoginSteps, LoginPage, DashboardPage"]
    P7 --> P8["8. Admin Panel option is visible<br/>LoginSteps, DashboardPage"]
```

| Phase | What happens | Step class | Page and helper classes |
|---|---|---|---|
| 1. Registration | Open the site, go to Sign Up, fill the form with the generated user, pick a group, click Create Account, accept the success popup | `CommonSteps`, `RegistrationSteps` | `HomePage`, `RegistrationPage` |
| 2. Admin logs in | Enter the admin email and password from `config.properties`, submit, check the dashboard | `LoginSteps` | `LoginPage`, `DashboardPage` |
| 3. Admin approves | Menu, Admin Panel, Approvals, search for the new user's email, click Approve, check the success message | `NewUserApprovalSteps` | `NewUserApprovalPage` |
| 4. Save the user | After approval, the user's email and password are stored in MySQL (only when the database is on) | `NewUserApprovalSteps` | `DatabaseUtils` |
| 5. Role change | Admin Panel, Users, search the email, select the Admin role, accept the two confirmation popups | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage` |
| 6. Logout | Back to the website, Menu, Logout, accept the logout popup, check the home page | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage` |
| 7. User logs in | Click login, enter the registered user's email and password, submit | `CommonSteps`, `LoginSteps` | `HomePage`, `LoginPage`, `DashboardPage` |
| 8. Final check | Open the Menu and confirm the Admin Panel option exists, which proves the role change worked | `LoginSteps` | `DashboardPage` |

<details>
<summary>Step-by-step table for the full journey (34 steps)</summary>

| # | Feature step | Step class | Page method |
|---|---|---|---|
| 1 | Given I am on home page | `CommonSteps` | `HomePage.verifyHomePageIsDisplayed` |
| 2 | And I click login button | `CommonSteps` | `HomePage.clickLoginButton` |
| 3 | And I click on the Sign Up Here hyperlink | `RegistrationSteps` | `RegistrationPage.clickOnSignUpHereHyperLink` |
| 4 | And I enter first Name | `RegistrationSteps` | `RegistrationPage.enterFirstName` |
| 5 | And I enter Last Name | `RegistrationSteps` | `RegistrationPage.enterLastName` |
| 6 | And I enter Email | `RegistrationSteps` | `RegistrationPage.enterEmail` |
| 7 | And I enter password | `RegistrationSteps` | `RegistrationPage.enterPassword` |
| 8 | And I enter confirm password | `RegistrationSteps` | `RegistrationPage.enterConfirmPassword` |
| 9 | And Click on dropdown to select group | `RegistrationSteps` | `RegistrationPage.selectGroupFromDropdown` |
| 10 | When I click Create Account button | `RegistrationSteps` | `RegistrationPage.clickCreateAccountButton` |
| 11 | Then I should see Registration submitted successfully popup screen | `RegistrationSteps` | `RegistrationPage.verifySuccessfulUserCreateAccount` |
| 12 | And I enter username on the Login page | `LoginSteps` | `LoginPage.enterUsernameOnLoginPage` (admin) |
| 13 | And I enter the password on the Login page | `LoginSteps` | `LoginPage.enterPasswordOnLoginPage` (admin) |
| 14 | When I click submit button | `LoginSteps` | `LoginPage.clickLoginButtonOnLoginPage` |
| 15 | Then I should be logged in successfully | `LoginSteps` | `DashboardPage.verifyLoginSuccess` |
| 16 | And I click menu button | `NewUserApprovalSteps` | `NewUserApprovalPage.clickOnDashboardMenuButton` |
| 17 | And I click the Admin Panel button | `NewUserApprovalSteps` | `NewUserApprovalPage.clickOnAdminPanelButton` |
| 18 | And I click on Approval button | `NewUserApprovalSteps` | `NewUserApprovalPage.clickOnApprovalsButton` |
| 19 | And I search for the new user email | `NewUserApprovalSteps` | `NewUserApprovalPage.searchForUserToApprove` |
| 20 | When I click on the Approve button | `NewUserApprovalSteps` | `NewUserApprovalPage.clickOnApproveButtonOption` |
| 21 | Then I should be successfully approved the new user | `NewUserApprovalSteps` | `NewUserApprovalPage.verifyUserApprovalsSuccessMessageIsDisplayed`, then `DatabaseUtils.insertUser` |
| 22 | Given User has an approved account to login on Ndosi website | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.userApprovedToLoginToNdosiWebsite` |
| 23 | And I click Users on the Admin Panel | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.clickUsersOnAdminPanel` |
| 24 | And I search for the user email to be made an admin user | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.searchUserForAdminApproval` |
| 25 | And I select the Admin option from the dropdown under Roles | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.selectAdminRoleFromDropdown` |
| 26 | When I select OK to accept to changing user to an admin role | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.selectOkToChangeRole` |
| 27 | Then I should select OK to accept user role has been changed successfully | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.selectOkToAcceptChangedRole` |
| 28 | And I click on the Back to Website button | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.clickBackToWebsiteButton` |
| 29 | And I click on Menu from dashboard | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.clickMenuButtonOnDashboard` |
| 30 | And I click on Logout button | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.clickLogoutButton` |
| 31 | When I accept popup confirmation to logout | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.acceptLogoutPopup` |
| 32 | Then I should be back on Home page | `MakeUserAnAdminSteps` | `MakeUserAnAdminPage.verifyHomePage` |
| 33 | And I click login button, then the registered user's email and password, then submit | `CommonSteps`, `LoginSteps` | `HomePage.clickLoginButton`, `LoginPage` methods |
| 34 | And I should see the Admin Panel option on the dashboard | `LoginSteps` | `DashboardPage.verifyAdminPanelIsAvailable` |

</details>

---

## 4. Class guide

### Runner

| Class | Job |
|---|---|
| `TestRunner` | Starts Cucumber on the JUnit Platform. It sets the feature folder, the glue package (`Steps`), the report plugins and the **tag filter** that decides which scenarios run. |

### Steps (glue)

| Class | Job |
|---|---|
| `Base` | Parent of every step class. In its constructor it creates all page objects, reads the admin account from the config, and gets the scenario's `UserData` from `Hooks`. |
| `Hooks` | `@Before` opens the browser and creates the user. A second `@Before` (only for `@loginFromDb`) loads the saved user from the database. `@AfterStep` takes a screenshot. `@After` closes the browser. |
| `CommonSteps` | Steps shared by several features: `I am on home page` and `I click login button`. Each shared step is defined once, here. |
| `RegistrationSteps` | Registration form steps. The values come from `UserData`, not from the feature file. |
| `LoginSteps` | Admin login, registered-user login, login check, and the Admin Panel check. |
| `NewUserApprovalSteps` | The admin approves the new user, and the approved user is saved to MySQL (when enabled). |
| `MakeUserAnAdminSteps` | Role change, confirmation popups, back to website, logout. |

### Pages (Page Objects)

Each class holds the locators of one screen and the actions a user can do there. Steps never touch Selenium directly.

| Class | Screen |
|---|---|
| `BasePage` | Not a screen. Shared helpers: wait for visible or clickable, click, type text, select from a dropdown by text or value, read and accept a browser alert. The default wait is 20 seconds. |
| `HomePage` | Home page and its Login link |
| `RegistrationPage` | Sign-up form and the success popup |
| `LoginPage` | Login form (the same form for admin and normal users) |
| `DashboardPage` | Dashboard after login: Welcome text, Menu, Admin Panel option |
| `NewUserApprovalPage` | Admin Panel, Approvals list, search and Approve |
| `MakeUserAnAdminPage` | Admin Panel Users list, role dropdown, confirmation popups, logout |

### Test data and utilities

| Class | Job |
|---|---|
| `UserData` | Holds one user: first name, last name, email, password. `UserData.random()` makes a new random user (email looks like `first.last123@gmail.com`, password is a fixed test value). `UserData.forLogin(email, password)` rebuilds a saved user from the database. The constructor is private on purpose. |
| `BrowserFactory` | Starts Chrome. With `-Dheadless=true` it runs headless at 1920x1080. It also keeps browser popups open so the tests can read them. |
| `ConfigReader` | Reads `config.properties`, then `config.local.properties` if it exists (its values win). `getRequired` fails with a clear message when a key is missing, and `getOptional` returns a default instead. |
| `DatabaseUtils` | `isEnabled()`, `insertUser(user)` and `findLatestUser()`. It does nothing unless `db.enabled=true`. |

---

## 5. Feature files and tags

| Feature file | Scenario | Tags | What it checks |
|---|---|---|---|
| `Registration.feature` | User registration to Ndosi website | `@registration`, `@userRegistration` | A new user can register and sees the success popup |
| `Login.feature` | Login to Ndosi website | `@login` | The admin can log in |
| `Login.feature` | Login with a previously registered and approved user | `@login` (inherited), `@loginFromDb` | A user saved in MySQL can log in. Local runs only |
| `NewUserApproval.feature` | Newly registered user approval | `@newUserApproval` | The admin can approve a new user |
| `makeUserAnAdmin.feature` | Make a user an admin | `@makeUserAnAdmin` | The full journey from section 3.4 |

Good to know:

- The `Background` in `NewUserApproval.feature` and `makeUserAnAdmin.feature` registers a new user and logs the admin in before the scenario starts. Each scenario is independent and opens its own browser.
- Text in angle brackets, such as `<firstName>`, is only a label. The real values come from `UserData` and from `config.properties`.
- A tag on the `Feature:` line applies to all its scenarios. That is why `@loginFromDb` also carries `@login`.

---

## 6. Getting started

### Prerequisites

- JDK 21
- Maven 3.x
- Google Chrome (Selenium Manager downloads the matching driver automatically)
- IntelliJ IDEA (recommended)

### Get the code

```
git clone https://github.com/makofanegift/Gift_Final_Assessment_Nov2026_2.git
cd Gift_Final_Assessment_Nov2026_2
```

### Run the tests

| How | Command or action |
|---|---|
| IntelliJ | Open `TestRunner` and click Run |
| Maven | `mvn test` |
| Maven, headless Chrome (as in CI) | `mvn test -Dheadless=true` |

### Choose which scenarios run

Open `TestRunner.java` and change the tag filter:

```java
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@makeUserAnAdmin")
```

Examples: `"@login"`, `"@newUserApproval"`, `"@makeUserAnAdmin"`, or `"@userRegistration or @login"`.

While running you will see lines such as `'cucumber.filter.tags=...' did not match this scenario`. They are not errors. Cucumber is only skipping scenarios that do not carry your tag.

---

## 7. Configuration

### `config.properties` (committed)

| Key | Meaning |
|---|---|
| `browser` | Browser to use. `chrome` is the one tested |
| `base.url` | Address of the Ndosi website |
| `adminUsername` | Email of the admin test account |
| `adminPassword` | Password of the admin test account |

### `config.local.properties` (local only, never committed)

This file is listed in `.gitignore`. It is optional. Without it, the database is switched off.

| Key | Meaning |
|---|---|
| `db.enabled` | `true` to save and load users in MySQL. Missing or `false` means off |
| `db.dburl` | JDBC address, for example `jdbc:mysql://<host>:3306/<database>` |
| `db.dbusername` | Database user |
| `db.dbpassword` | Database password |

Rules for `.properties` files:

- Do not put quotes around values. A quote becomes part of the value and breaks the connection.
- Do not add spaces at the end of a line.
- Never commit real credentials. This repository is public.

---

## 8. Optional MySQL storage

Purpose: remember a user that was registered and approved, so a later run can log in with that user without registering again.

**It is off by default and works on local runs only.** CI has no `config.local.properties`, so it never connects to the database.

### Table

Table name: `FinalAssessmsntGift`

| Column | Notes |
|---|---|
| `user_id` | Integer, auto-increment, primary key |
| `email` | Required and unique |
| `password_hash` | Required. It holds the fixed test password as plain text, so use this only for throwaway test accounts |
| `firstName` | Name of the user |
| `lastName` | Name of the user |

### When the database is used

1. **Save:** at the end of the approval step (`NewUserApprovalSteps`), `DatabaseUtils.insertUser` stores the approved user. Only approved users end up in the table.
2. **Load:** a scenario tagged `@loginFromDb` makes `Hooks.loadUserFromDb` read the newest row with `DatabaseUtils.findLatestUser`. The login steps then type that user's email and password.

### How to use it

1. Create `src/test/resources/config.local.properties` with the four keys from section 7.
2. Run a flow that approves a user, for example the `@newUserApproval` tag. A new row appears in the table.
3. Switch the tag filter to `@loginFromDb` and run again. The scenario logs in with the saved user.

If the table is empty, `@loginFromDb` stops with `No saved user found`. Run step 2 first.

---

## 9. Reports and screenshots

| Report | Location |
|---|---|
| Extent Spark report (main report) | `test-output/SparkReport <date>/Reports/nodosiAutomation.html` |
| Screenshots used by the Extent report | `test-output/SparkReport <date>/Screenshots/` (keep this folder next to `Reports`) |
| Cucumber HTML report | `target/cucumber-report.html` |

- A screenshot is attached after every step.
- Selenium cannot photograph a browser popup (alert). While a popup is open the screenshot is skipped, and the step that handles the popup takes over.
- Each day gets its own report folder, and runs on the same day overwrite each other.
- `test-output/` and `target/` are not committed.

---

## 10. CI with GitHub Actions

Workflow file: `.github/workflows/ndosiWeb-ci.yml`

| Job | What it does |
|---|---|
| **Build** | Checks out the code, sets up Java 21 with a Maven cache, and compiles the main and test code |
| **Web UI test** | Runs after Build. Runs `mvn test -Dheadless=true` on Ubuntu with headless Chrome, then uploads the reports as the artifact `web-test-results` (kept for 7 days) |

When it runs:

- On every push and pull request
- Manually, from the Actions tab (Run workflow)
- Nightly at 22:07 UTC, which is 00:07 South African time

Notes:

- Scheduled runs only start from the workflow file on the default branch (`main`). GitHub may start them a few minutes late.
- CI never uses the database, because the local config file is not in the repository. A `@loginFromDb` scenario stops before its steps.
- The tag filter in `TestRunner` also decides which scenarios CI runs.
- Failure emails go out only for failed runs.

---

## 11. Troubleshooting

| Problem | Likely cause and fix |
|---|---|
| `Keys to send must be set` | A test value is `null`. Check that `UserData` assigns the constructor parameters to its fields |
| Login button not found in headless or CI runs | The window was too small, so the site showed its mobile menu. `BrowserFactory` sets a 1920x1080 window for headless runs. Do not call `maximize()` in headless mode |
| Timeout on the Users search box | The Users list loads slowly. The search step waits up to 60 seconds. Check the screenshot of the failed step |
| `Access denied ... to database` | Check `db.dburl` in `config.local.properties`. A stray quote or space at the end becomes part of the database name |
| `Duplicate entry ... for key 'email'` | The same user was saved twice. `insertUser` must be called in one place only |
| `No saved user found` | The table is empty. Run an approval scenario locally first |
| Scenario shows as undefined | The step text in the feature file does not match the annotation. Copy the line exactly, including capital letters |
| Push is rejected for `.github/workflows` | The Git access token needs the `workflow` permission |
| CI says a Maven plugin could not be resolved | A temporary download problem. Re-run the failed job. If it repeats, delete the Maven cache under Actions, then Caches |

---

## 12. How to add a new test

1. **Write the scenario** in a file under `src/test/resources/Features/`. Add a tag on the scenario.
2. **Reuse existing steps** where the wording already exists. Copy the text exactly. Put steps used by more than one feature in `CommonSteps`.
3. **Add a step method** in the right step class. It should only call page methods.
4. **Add a page method** in the right page class, with the locator as a `@FindBy` field. Use the `BasePage` helpers so waits are handled for you.
5. **Add the tag** to the filter in `TestRunner` and run it.
6. **Keep secrets out of git.** Anything private goes in `config.local.properties`.

---

## 13. Glossary

| Term | Meaning |
|---|---|
| Feature file | A text file in plain English that describes behaviour using Given, When and Then steps |
| Scenario | One test case inside a feature file |
| Background | Steps that run before every scenario in a feature file |
| Tag | A label such as `@login` used to choose which scenarios run |
| Step definition | The Java method that runs when Cucumber matches a line from a feature file |
| Page Object | A class that represents one screen and holds its locators and actions |
| Hook | Code that runs automatically before or after each scenario or step |
| Headless | Running Chrome without showing a window, used in CI |
| Explicit wait | Waiting for a specific element to appear, instead of a fixed pause |
