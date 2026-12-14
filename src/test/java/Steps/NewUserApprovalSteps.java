package Steps;

import Utils.DatabaseUtils;
import io.cucumber.java.en.*;

public class NewUserApprovalSteps extends Base {

    @Given("I am on logged-in admin dashboard")
    public void i_am_on_logged_in_admin_dashboard() {
        dashboardPage.verifyLoginSuccess();

    }
    @And("I click menu button")
    public void i_click_menu_button() {
        newlyRegisteredUserApprovalPage.clickOnDashboardMenuButton();

    }
    @And("I click the Admin Panel button")
    public void i_click_the_admin_panel_button() {
        newlyRegisteredUserApprovalPage.clickOnAdminPanelButton();

    }
    @And("I click on Approval button")
    public void i_click_on_approval_button() {
        newlyRegisteredUserApprovalPage.clickOnApprovalsButton();

    }
    @And("I search for the new user email")
    public void i_search_for_the_new_user_email() {
        newlyRegisteredUserApprovalPage.searchForUserToApprove(userData.getEmail());

    }
    @When("I click on the Approve button")
    public void i_click_on_the_approve_button() {
        newlyRegisteredUserApprovalPage.clickOnApproveButtonOption();

    }
    @Then("I should be successfully approved the new user")
    public void i_should_be_successfully_approved_the_new_user() {
        newlyRegisteredUserApprovalPage.verifyUserApprovalsSuccessMessageIsDisplayed();
        DatabaseUtils.insertUser(userData);

    }
}
