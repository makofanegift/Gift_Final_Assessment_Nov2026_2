package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    @FindBy(xpath = "//span[text()='Welcome']")
    WebElement welcomeText;

    public DashboardPage(WebDriver driver){
        super(driver);

    }

    public void verifyLoginSuccess() {
        verifyElementIsDisplayed(welcomeText);

    }

}
