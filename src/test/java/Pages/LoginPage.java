package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "login-email")
    WebElement usernameFieldOnLoginPageXpath;

    @FindBy(id = "login-password")
    WebElement passwordFieldOnLoginPageXpath;

    @FindBy(id = "login-submit")
    WebElement loginButtonOnLoginPageXpath;

    public LoginPage(WebDriver driver){
        super(driver);

    }

    public void enterUsernameOnLoginPage(String username){
        enterText(usernameFieldOnLoginPageXpath, username);

    }

    public void enterPasswordOnLoginPage(String password){
        enterText(passwordFieldOnLoginPageXpath, password);

    }

    public void clickLoginButtonOnLoginPage(){
        click(loginButtonOnLoginPageXpath);

    }


}
