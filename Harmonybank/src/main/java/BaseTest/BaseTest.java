package BaseTest;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.BrowserFactory;
import utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        // 1. Browser initialize from config file
        driver = BrowserFactory.getDriver(
                ConfigReader.getProperty("browser")
        );

        // 2. Maximize browser window
        driver.manage().window().maximize();

        // 3. Open application URL
        driver.get(ConfigReader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        // 4. Quit browser after each test
        if (driver != null) {
            driver.quit();
            System.out.println("Driver Succefully quite");
        }
    }
}
