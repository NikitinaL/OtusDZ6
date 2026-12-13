import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class WebDriverFactory {

    private WebDriverFactory() {
    }

    public static WebDriver create(String webDriverName) {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));

        switch (BrowserType.fromString(webDriverName)) {
            case CHROME: {
                ChromeOptions options = new ChromeOptions();
                options.addArguments(headless ? "--headless=new" : "--start-maximized");
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(options);
            }
            case FIREFOX: {
                FirefoxOptions options = new FirefoxOptions();
                options.addArguments(headless ? "--headless" : "--start-maximized");
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver(options);
            }
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + webDriverName);
        }
    }

    public static WebDriver create(String webDriverName, Object options) {
        switch (BrowserType.fromString(webDriverName)) {
            case CHROME:
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver((ChromeOptions) options);
            case FIREFOX:
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver((FirefoxOptions) options);
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + webDriverName);
        }
    }

    public static WebDriver createNewDriver(String webDriverName) {
        return create(webDriverName);
    }

    public static WebDriver createNewDriver(String webDriverName, Object options) {
        return create(webDriverName, options);
    }
}
