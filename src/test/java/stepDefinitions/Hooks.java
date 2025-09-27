package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.DriverManager;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        driver = DriverManager.getDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                // Capture screenshot
                File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                String screenshotName = scenario.getName().replaceAll(" ", "_") + ".png";
                String destPath = System.getProperty("user.dir") + "/target/screenshots/" + screenshotName;
                FileUtils.copyFile(srcFile, new File(destPath));
                
                // Attach file path to scenario (optional)
                scenario.attach(FileUtils.readFileToByteArray(new File(destPath)), "image/png", screenshotName);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
