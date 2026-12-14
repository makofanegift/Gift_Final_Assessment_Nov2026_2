package Steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;

// Steps shared by more than one feature file (Registration, Login, ...).
public class CommonSteps extends Base{

    @Given("I am on home page")
    public void i_am_on_home_page() {
        homePage.verifyHomePageIsDisplayed();

    }

    @And("I click login button")
    public void i_click_login_button() {
        homePage.clickLoginButton();

    }

}
