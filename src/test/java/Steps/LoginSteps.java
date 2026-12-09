package Steps;

import Steps.Base;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;

public class LoginSteps extends Base {

    @And("I enter username on the Login page (.*)$")
    public void i_enter_username_on_the_login_page(String username) {
        loginPage.enterUsernameOnLoginPage(adminUsername);

    }
    @And("I enter the password on the Login page (.*)$")
    public void i_enter_the_password_on_the_login_pag(String password) {
        loginPage.enterPasswordOnLoginPage(adminPassword);

    }
    @When("I click submit button")
    public void i_click_submit_button() {
        loginPage.clickLoginButtonOnLoginPage();

    }
    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        dashboardPage.verifyLoginSuccess();

    }

    @And("I enter the registered user email on the Login Page")
    public void iEnterTheRegisteredUserEmailOnTheLoginPage() {
        loginPage.enterUsernameOnLoginPage(userData.getEmail());

    }

    @And("I enter the registered user password on the Login Page")
    public void iEnterTheRegisteredUserPasswordOnTheLoginPage() {
        loginPage.enterPasswordOnLoginPage(userData.getPassword());

    }

    @And("I should see the Admin Panel option on the dashboard")
    public void iShouldSeeTheAdminPanelOptionOnTheDashboard() {
        dashboardPage.verifyAdminPanelIsAvailable();

    }
}