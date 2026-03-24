package rahulshetty.AbstractComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

// Browser imports
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

import RahulShettyAcademy.SeleniumFrameWorkDesign.LandingPage;

public class BaseTest {

    public WebDriver driver;
    public Properties prop;

    public WebDriver initializeDriver() throws IOException {

        prop = new Properties();

        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir") + "//src//main//java//resources//GlobalData.properties");
        prop.load(fis);

        // 🔥 Runtime override (priority: command line > properties file)
        String browserName = System.getProperty("browser") != null
                ? System.getProperty("browser")
                : prop.getProperty("browser");

        System.out.println("Launching browser: " + browserName);

        // ✅ Multiple browser support
        switch (browserName.toLowerCase()) {

            case "chrome":
                driver = new ChromeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                System.out.println("Browser not supported, launching Chrome by default");
                driver = new ChromeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        return driver;
    }

    public LandingPage launchApplication() throws IOException {

        driver = initializeDriver();
        driver.get(prop.getProperty("url"));

        return new LandingPage(driver);
    }

    public String getScreenshot(String testCaseName) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String path = System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";

        FileUtils.copyFile(source, new File(path));

        return path;
    }
}