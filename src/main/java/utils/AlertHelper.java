package utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class AlertHelper {

    public static void handleAlertIfPresent(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            System.out.println("⚠️ Alert text: " + alert.getText());
            alert.accept();  // or alert.dismiss();
            System.out.println("✅ Alert handled successfully.");
        } catch (NoAlertPresentException e) {
            // No alert → nothing to do
        }
    }
}
