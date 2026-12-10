package Utils;

import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.util.Locale;

public class BrowserFactory {

    static WebDriver driver;

    public static WebDriver startBrowser(String browserChoice, String url) {

        // Headless is off by default (local runs). CI passes -Dheadless=true.
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080",
                    "--no-sandbox", "--disable-dev-shm-usage");
        }
        options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);

        switch (browserChoice.toLowerCase(Locale.ROOT)) {
            case "chrome":
                driver = new ChromeDriver(options);
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "internet explorer":
                driver = new InternetExplorerDriver();
                break;
            default:
                driver = new SafariDriver();
                break;
        }

        // In headless mode maximize() shrinks the window, so keep --window-size instead.
        if (!headless) {
            driver.manage().window().maximize();
        }
        driver.get(url);
        return driver;
    }

}
