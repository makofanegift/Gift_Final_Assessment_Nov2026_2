package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    @FindBy(xpath = "//span[text()='Welcome']")
    WebElement welcomeText;

    @FindBy(xpath = "//span[text()='Menu']")
    WebElement verifyDashboardMenuButtonIsDisplayedXpath;


    public DashboardPage(WebDriver driver){
        super(driver);

    }

    public void verifyLoginSuccess() {
        verifyElementIsDisplayed(welcomeText);
        verifyElementIsDisplayed(verifyDashboardMenuButtonIsDisplayedXpath);

    }

}
