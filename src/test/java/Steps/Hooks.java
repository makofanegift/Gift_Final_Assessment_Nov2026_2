package Steps;

import TestData.UserData;
import Utils.BrowserFactory;
import Utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<UserData> USER_DATA = new ThreadLocal<>();

    public static UserData getUserData(){

        return USER_DATA.get();
    }

    @Before
    public void openBrowser(){
        String browser = ConfigReader.getRequired("browser");
        String url = ConfigReader.getRequired("base.url");
        DRIVER.set(BrowserFactory.startBrowser(browser, url));

        USER_DATA.set(new UserData());

    }

    public static WebDriver getDriver(){
        WebDriver driver = DRIVER.get();
        if(driver == null){
            throw new IllegalStateException("The driver has not been started.");
        }
        return driver;

    }

//    @After
//    public void closeBrowser(){
//        WebDriver driver = DRIVER.get();
//        if(driver != null){
//            driver.quit();
//
//        }
//    }

    @AfterStep
    public void addScreenshots(Scenario scenario){
      //  if(scenario.isFailed()){
        try{
            byte[] screenshot = ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "image");
        }catch (UnhandledAlertException e){
            // an alert is open; the step that handles it takes over

        }

    }


}
