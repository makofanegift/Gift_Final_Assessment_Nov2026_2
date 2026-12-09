package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    @FindBy(xpath = "//span[text()='Welcome']")
    WebElement welcomeText;

    @FindBy(xpath = "//span[text()='Menu']")
    WebElement verifyDashboardMenuButtonIsDisplayedXpath;

    @FindBy(xpath = "//span[text()='Admin Panel']")
    WebElement adminPanelOptionXpath;


    public DashboardPage(WebDriver driver){
        super(driver);

    }

    public void verifyLoginSuccess() {
        verifyElementIsDisplayed(welcomeText);
        verifyElementIsDisplayed(verifyDashboardMenuButtonIsDisplayedXpath);

    }

    public void verifyAdminPanelIsAvailable(){
        click(verifyDashboardMenuButtonIsDisplayedXpath);
        verifyElementIsDisplayed(adminPanelOptionXpath);

    }

}
