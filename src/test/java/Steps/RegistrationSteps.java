package Steps;

import Utils.DatabaseUtils;
import io.cucumber.java.en.*;

public class RegistrationSteps extends Base{

    @And("I click on the Sign Up Here hyperlink")
    public void i_click_on_the_sign_up_here_hyperlink() {
        registrationPage.clickOnSignUpHereHyperLink();

    }
    @And("I enter first Name (.*)$")
    public void i_enter_first_name(String firstName) {
        registrationPage.enterFirstName(userData.getFirstName());

    }
    @And("I enter Last Name (.*)$")
    public void i_enter_last_name(String lastName) {
        registrationPage.enterLastName(userData.getLastName());


    }
    @And("I enter Email (.*)$")
    public void i_enter_email(String email) {
        registrationPage.enterEmail(userData.getEmail());

    }
    @And("I enter password (.*)$")
    public void i_enter_password(String password) {
        registrationPage.enterPassword(userData.getPassword());

    }
    @And("I enter confirm password (.*)$")
    public void i_enter_confirm_password(String confirmPassword) {
        registrationPage.enterConfirmPassword(userData.getPassword());

    }
    @And("Click on dropdown to select group")
    public void click_on_dropdown_to_select_group() {
        registrationPage.selectGroupFromDropdown("Do Not Use (2026)");

    }
    @When("I click Create Account button")
    public void i_click_create_account_button() {
        registrationPage.clickCreateAccountButton();

    }
    @Then("I should see Registration submitted successfully popup screen")
    public void i_should_see_registration_submitted_successfully_popup_screen() {
        registrationPage.verifySuccessfulUserCreateAccount();
        //DatabaseUtils.insertUser(userData);

    }
}
