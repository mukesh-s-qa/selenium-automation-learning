package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By finishBtn = By.id("finish");
    private By completionMsg = By.xpath("//h2[@data-test='complete-header']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterCheckoutInfo(String First_Name, String Last_Name, String Zip_Code) {
        driver.findElement(firstName).sendKeys(First_Name);
        driver.findElement(lastName).sendKeys(Last_Name);
        driver.findElement(postalCode).sendKeys(Zip_Code);
        driver.findElement(continueBtn).click();
    }

    public void finishCheckout() {
        driver.findElement(finishBtn).click();
    }

    public String getCompletionMessage() {
        return driver.findElement(completionMsg).getText();
    }
}
