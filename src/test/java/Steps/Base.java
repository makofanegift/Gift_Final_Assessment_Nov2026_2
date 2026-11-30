package Steps;

import Pages.DashboardPage;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.RegistrationPage;
import TestData.UserData;
import Utils.BrowserFactory;
import Utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {

    final WebDriver driver;

    final HomePage homePage;
    final RegistrationPage registrationPage;
    final UserData userData;
    final LoginPage loginPage;
    final String adminUsername;
    final String adminPassword;
    final DashboardPage dashboardPage;


    public Base(){
        driver = Hooks.getDriver();
        homePage = PageFactory.initElements(driver, HomePage.class);
        registrationPage = PageFactory.initElements(driver, RegistrationPage.class);
        userData = new UserData();
        loginPage = PageFactory.initElements(driver, LoginPage.class);
        adminUsername = ConfigReader.getRequired("adminUsername");
        adminPassword = ConfigReader.getRequired("adminPassword");
        dashboardPage = PageFactory.initElements(driver, DashboardPage.class);

    }


}
