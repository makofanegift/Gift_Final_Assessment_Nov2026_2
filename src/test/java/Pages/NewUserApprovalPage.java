package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NewUserApprovalPage extends BasePage {

    @FindBy(xpath = "//span[text()='Menu']")
    WebElement dashboardMenuButtonXpath;

    @FindBy(xpath = "//span[text()='Admin Panel']")
    WebElement dashboardAdminPanelButtonXpath;

    @FindBy(xpath = "//button[contains(text(),'Approvals')]")
    WebElement approvalsButtonXpath;

    @FindBy(xpath = "//input[@placeholder='Search by name or email...']")
    WebElement userApprovalSearchBarXpath;

//    @FindBy(xpath = "//h1[contains(.,'User Approvals')]")
//    WebElement verifyUserApprovalsPageIsDisplayedXpath;

    @FindBy(xpath = "//button[contains(.,'Approve')]")
    WebElement approveButtonOptionXpath;

    @FindBy(xpath = "//div[text()='User approved successfully!']")
    WebElement userApprovalsSuccessMessageXpath;

    public NewUserApprovalPage(WebDriver driver){
        super(driver);
    }

    public void clickOnDashboardMenuButton(){
        waitUntilElementToBeClickable(dashboardMenuButtonXpath);
        click(dashboardMenuButtonXpath);

    }

    public void clickOnAdminPanelButton(){
        waitUntilElementToBeClickable(dashboardAdminPanelButtonXpath);
        click(dashboardAdminPanelButtonXpath);

    }

    public void clickOnApprovalsButton(){
        waitUntilElementToBeClickable(approvalsButtonXpath);
        click(approvalsButtonXpath);

    }
    public void searchForUserToApprove(String userToApprove){
        //verifyElementIsDisplayed(verifyUserApprovalsPageIsDisplayedXpath);
        verifyElementIsDisplayed(userApprovalSearchBarXpath);
        enterText(userApprovalSearchBarXpath, userToApprove);
    }

    public void clickOnApproveButtonOption(){
        verifyElementIsDisplayed(approveButtonOptionXpath);
        click(approveButtonOptionXpath);

    }

    public void verifyUserApprovalsSuccessMessageIsDisplayed(){
        verifyElementIsDisplayed(userApprovalsSuccessMessageXpath);
    }


}
