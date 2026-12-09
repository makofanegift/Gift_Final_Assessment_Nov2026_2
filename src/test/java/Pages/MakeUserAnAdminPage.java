package Pages;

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

    public void userApprovedToLoginToNdosiWebsite() {
        verifyElementIsDisplayed(userHasAnApprovedAccountXpath);

    }

    public void clickUsersOnAdminPanel() {
        click(clickUsersOnTheAdminPanelXpath);


    }

    public void searchUserForAdminApproval(String searchTheUser) {
        waitUntilElementIsVisible(usersSearchBarXpath, 60);   // Users list can load slowly on CI
        enterText(usersSearchBarXpath, searchTheUser);
    }


    public void selectAdminRoleFromDropdown(String userRole) {
        selectElementFromDropdownByValue(selectUserRoleFromDropdownXpath, userRole);


    }

    public void selectOkToChangeRole() {
        String changeRoleAlertMessage = getAlertTextAndAccept();
        assertTrue("Unexpected alert message: " + changeRoleAlertMessage,
                changeRoleAlertMessage.contains("Are you sure you want to change this user's role"));

    }

    public void selectOkToAcceptChangedRole() {
        String userRoleUpdatedAlertMessage = getAlertTextAndAccept();
        assertTrue("Unexpected alert message: " + userRoleUpdatedAlertMessage,
                userRoleUpdatedAlertMessage.contains("User role updated"));


    }

    public void clickBackToWebsiteButton() {
        click(clickBackToWebsiteButtonXpath);

    }

    public void clickMenuButtonOnDashboard() {
        verifyElementIsDisplayed(verifyDashboardMenuButtonIsDisplayedXpath);
        click(verifyDashboardMenuButtonIsDisplayedXpath);


    }

    public void clickLogoutButton() {
        waitUntilElementIsVisible(clickLogoutButtonXpath);
        click(clickLogoutButtonXpath);


    }

    public void acceptLogoutPopup() {
        String logoutAlertMessage = getAlertTextAndAccept();
        assertTrue("Unexpected alert message: " + logoutAlertMessage,
                logoutAlertMessage.contains("Are you sure you want to logout?"));

    }

    public void verifyHomePage() {
        verifyElementIsDisplayed(homePageLoginButton);

    }

    
}
