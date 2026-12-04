package Pages;

import Steps.MakeUserAnAdminSteps;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static org.testng.AssertJUnit.assertTrue;

public class MakeUserAnAdminPage extends BasePage{

    @FindBy(xpath = "//div[text()='User approved successfully!']")
    WebElement userHasAnApprovedAccountXpath;

    @FindBy(xpath = "//button[contains(.,'Users')]")
    WebElement clickUsersOnTheAdminPanelXpath;

    @FindBy(xpath = "//input[contains(@placeholder,'users')]")
    WebElement usersSearchBarXpath;

    @FindBy(xpath = "//select[option[@value='admin'] and option[@value='admin'] and option[@value='instructor']]")
    WebElement selectUserRoleFromDropdownXpath;

    @FindBy(xpath = "//button[contains(normalize-space(),'Back to Website')]")
    WebElement clickBackToWebsiteButtonXpath;

    @FindBy(xpath = "//span[text()='Menu']")
    WebElement verifyDashboardMenuButtonIsDisplayedXpath;

    @FindBy(xpath = "//span[text()='Logout']")
    WebElement clickLogoutButtonXpath;

    @FindBy(xpath = "//span[text()='Login']")
    WebElement homePageLoginButton;



    public MakeUserAnAdminPage(WebDriver driver){
        super(driver);

    }

    @Given("User has an approved account to login on Ndosi website")
    public void user_has_been_approved_to_login_on_ndosi_website() {
        verifyElementIsDisplayed(userHasAnApprovedAccountXpath);

    }
    @And("I click Users on the Admin Panel")
    public void i_click_users_on_the_admin_panel() {
        click(clickUsersOnTheAdminPanelXpath);


    }
    @And("I search for the user email to be made an admin user")
    public void i_search_for_the_user_email_to_be_made_an_admin_user(String searchTheUser) {
        verifyElementIsDisplayed(usersSearchBarXpath);
        enterText(usersSearchBarXpath, searchTheUser);

    }
    @And("I select the Admin option from the dropdown under Roles")
    public void i_select_the_admin_option_from_the_dropdown_under_roles(String userRole) {
        selectFromDropdownByVisibleText(selectUserRoleFromDropdownXpath, userRole);

    }
    @When("I select OK to accept to changing user to an admin role")
    public void i_select_ok_to_accept_to_changing_user_to_an_admin_role() {
        String changeRoleAlertMessage = getAlertTextAndAccept();
        assertTrue("Unexpected alert message: " + changeRoleAlertMessage,
                changeRoleAlertMessage.contains("Are you sure you want to change this user's role"));

    }
    @Then("I should select OK to accept user role has been changed successfully")
    public void i_should_select_ok_to_accept_user_role_has_been_changed_successfully() {
        String userRoleUpdatedAlertMessage = getAlertTextAndAccept();
        assertTrue("Unexpected alert message: " + userRoleUpdatedAlertMessage,
                userRoleUpdatedAlertMessage.contains("User role updated"));


    }
    @And("I click on the Back to Website button")
    public void i_click_on_the_back_to_website_button() {
        click(clickBackToWebsiteButtonXpath);

    }
    @And("I click on Menu from dashboard")
    public void i_click_on_menu_from_dashboard() {
        verifyElementIsDisplayed(verifyDashboardMenuButtonIsDisplayedXpath);
        click(verifyDashboardMenuButtonIsDisplayedXpath);


    }
    @And("I click on Logout button")
    public void i_click_on_logout_button() {
        waitUntilElementIsVisible(clickLogoutButtonXpath);
        click(clickLogoutButtonXpath);


    }
    @When("I accept popup confirmation to logout")
    public void i_accept_popup_confirmation_to_logout() {
        String logoutAlertMessage = getAlertTextAndAccept();
        assertTrue("Unexpected alert message: " + logoutAlertMessage,
                logoutAlertMessage.contains("Are you sure you want to logout?"));

    }
    @Then("I should be back on Home page")
    public void i_should_be_back_on_home_page() {
        verifyElementIsDisplayed(homePageLoginButton);

    }
}
