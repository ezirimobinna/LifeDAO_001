package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {

    public static WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups = {"Sanity", "Regression", "Master", "Datadriven"})
    @Parameters({"os", "browser"})
    public void setup(
            @Optional("windows") String os,
            @Optional("chrome") String br) throws IOException {

        // Load Config file
        FileReader file = new FileReader("src/test/resources/config.properties");
        p = new Properties();
        p.load(file);

        // Initialize Logger
        logger = LogManager.getLogger(this.getClass());
        logger.info("===== Starting setup for browser: " + br + " =====");

        // Browser setup with fallback
        try {
            switch (br.toLowerCase()) {
                case "chrome":
                    try {
                        driver = new ChromeDriver();
                        logger.info("✅ ChromeDriver initialized using Selenium Manager.");
                    } catch (Exception e) {
                        logger.warn("⚠️ ChromeDriver auto-setup failed. Using local driver...");
                        System.setProperty("webdriver.chrome.driver",
                                System.getProperty("user.dir") + "\\drivers\\chromedriver.exe");
                        driver = new ChromeDriver();
                    }
                    break;

                case "firefox":
                    try {
                        driver = new FirefoxDriver();
                        logger.info("✅ FirefoxDriver initialized using Selenium Manager.");
                    } catch (Exception e) {
                        logger.warn("⚠️ FirefoxDriver auto-setup failed. Using local driver...");
                        System.setProperty("webdriver.gecko.driver",
                                System.getProperty("user.dir") + "\\drivers\\geckodriver.exe");
                        driver = new FirefoxDriver();
                    }
                    break;

                case "edge":
                    try {
                        driver = new EdgeDriver();
                        logger.info("✅ EdgeDriver initialized using Selenium Manager.");
                    } catch (Exception e) {
                        logger.warn("⚠️ EdgeDriver auto-setup failed. Using local driver...");
                        System.setProperty("webdriver.edge.driver",
                                System.getProperty("user.dir") + "\\drivers\\msedgedriver.exe");
                        driver = new EdgeDriver();
                    }
                    break;

                default:
                    throw new IllegalArgumentException("❌ Invalid browser name: " + br);
            }

        } catch (Exception e) {
            logger.error("❌ Browser setup failed: " + e.getMessage(), e);
            throw e;
        }

        // Browser configurations
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Launch Application
        String appURL = p.getProperty("appURL");
        driver.get(appURL);
        logger.info("🌍 Application launched successfully at: " + appURL);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("🧹 Browser closed successfully.");
        }
    }

    public String captureScreen(String tname) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String target = System.getProperty("user.dir") + "/screenshots/" + tname + "_" + timestamp + ".png";
        File finalDestination = new File(target);
        source.renameTo(finalDestination);
        return target;
    }
}
