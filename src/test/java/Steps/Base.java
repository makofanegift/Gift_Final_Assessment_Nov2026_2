package Steps;

import Pages.*;
import TestData.UserData;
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
    final NewUserApprovalPage newlyRegisteredUserApprovalPage;


    public Base(){
        driver = Hooks.getDriver();
        homePage = PageFactory.initElements(driver, HomePage.class);
        registrationPage = PageFactory.initElements(driver, RegistrationPage.class);
        userData = Hooks.getUserData();
        loginPage = PageFactory.initElements(driver, LoginPage.class);
        adminUsername = ConfigReader.getRequired("adminUsername");
        adminPassword = ConfigReader.getRequired("adminPassword");
        dashboardPage = PageFactory.initElements(driver, DashboardPage.class);
        newlyRegisteredUserApprovalPage = PageFactory.initElements(driver, NewUserApprovalPage.class);

    }


}
