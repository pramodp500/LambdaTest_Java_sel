package Capabilities;

import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.*;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class testScenario2_Draganddrop {
    private WebDriver driver;

    @Parameters({"browser", "platform", "browserVersion"})
    @BeforeMethod
    public void setUp(String browser, String platform, String browserVersion) throws Exception {
        String username = "pramqa2025";
        String accessKey = "LT_rcCzH9ULzk30W21Z9oVvBnfN0CZp5CSg9ETGb5IyTsDkF7i";
        String gridURL = "https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub";

        MutableCapabilities options;

        if (browser.equalsIgnoreCase("Chrome")) {
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.setCapability("browserVersion", browserVersion);
            options = chromeOptions;
        } else if (browser.equalsIgnoreCase("Edge")) {
            EdgeOptions edgeOptions = new EdgeOptions();
            edgeOptions.setCapability("browserVersion", browserVersion);
            options = edgeOptions;
        } else if (browser.equalsIgnoreCase("Firefox")) {
            FirefoxOptions firefoxOptions = new FirefoxOptions();
            firefoxOptions.setCapability("browserVersion", browserVersion);
            options = firefoxOptions;
        } else if (browser.equalsIgnoreCase("Safari")) {
            SafariOptions safariOptions = new SafariOptions();
            safariOptions.setCapability("browserVersion", browserVersion);
            options = safariOptions;
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        // LambdaTest-specific capabilities
        Map<String, Object> ltOptions = new HashMap<String, Object>();
        ltOptions.put("platformName", platform);
        ltOptions.put("build", "LambdaTest Parallel Run");
        ltOptions.put("name", "Simple Form Demo Test - " + browser);
        ltOptions.put("project", "Accessibility 101");
        ltOptions.put("selenium_version", "4.0.0");

        options.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(new URL(gridURL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }  @Test
    public void testDragAndDropSlider() {
        try {
            driver.get("https://www.lambdatest.com/selenium-playground");

            // Click "Drag & Drop Sliders"
            driver.findElement(By.xpath("//a[normalize-space()='Drag & Drop Sliders']")).click();

            // Locate slider and its output
            WebElement slider = driver.findElement(By.xpath("//input[@value='15']"));
            WebElement rangeText = driver.findElement(By.xpath("//output[@id='rangeSuccess']"));

            // Move the slider
            Actions actions = new Actions(driver);
            actions.dragAndDropBy(slider, 215, 0).perform();
            Thread.sleep(1000);

            // Validate
            String value = rangeText.getText();
            if ("95".equals(value)) {
                System.out.println("✅ Slider moved to 95");
            } else {
                System.out.println("❌ Expected 95 but found " + value);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void tearDown() {
       if (driver != null) driver.quit();
    }
}