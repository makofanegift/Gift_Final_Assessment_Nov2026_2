package Steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.AssertJUnit.assertTrue;

public class MakeUserAnAdminSteps extends Base{

    @Given("User has an approved account to login on Ndosi website")
    public void user_has_been_approved_to_login_on_ndosi_website() {
        makeUserAnAdminPage.userApprovedToLoginToNdosiWebsite();

    }
    @And("I click Users on the Admin Panel")
    public void i_click_users_on_the_admin_panel() {
        makeUserAnAdminPage.clickUsersOnAdminPanel();


    }
    @And("I search for the user email to be made an admin user")
    public void i_search_for_the_user_email_to_be_made_an_admin_user() {
        makeUserAnAdminPage.searchUserForAdminApproval(userData.getEmail());

    }

    @And("I select the Admin option from the dropdown under Roles")
    public void i_select_the_admin_option_from_the_dropdown_under_roles() {
        makeUserAnAdminPage.selectAdminRoleFromDropdown("admin");

    }
    @When("I select OK to accept to changing user to an admin role")
    public void i_select_ok_to_accept_to_changing_user_to_an_admin_role() {
        makeUserAnAdminPage.selectOkToChangeRole();

    }
    @Then("I should select OK to accept user role has been changed successfully")
    public void i_should_select_ok_to_accept_user_role_has_been_changed_successfully() {
        makeUserAnAdminPage.selectOkToAcceptChangedRole();

    }
    @And("I click on the Back to Website button")
    public void i_click_on_the_back_to_website_button() {
        makeUserAnAdminPage.clickBackToWebsiteButton();

    }
    @And("I click on Menu from dashboard")
    public void i_click_on_menu_from_dashboard() {
        makeUserAnAdminPage.clickMenuButtonOnDashboard();


    }
    @And("I click on Logout button")
    public void i_click_on_logout_button() {
        makeUserAnAdminPage.clickLogoutButton();

    }
    @When("I accept popup confirmation to logout")
    public void i_accept_popup_confirmation_to_logout() {
        makeUserAnAdminPage.acceptLogoutPopup();

    }
    @Then("I should be back on Home page")
    public void i_should_be_back_on_home_page() {
        makeUserAnAdminPage.verifyHomePage();

    }

}
