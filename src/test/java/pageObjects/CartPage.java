package pageObjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {
    WebDriver driver;

    private By cartItems = By.className("inventory_item_name");
    private By checkoutButton = By.xpath("//button[@id='checkout']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean verifyProductInCart(String productName) {
        List<WebElement> items = driver.findElements(cartItems);
        for (WebElement item : items) {
            if (item.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }
    
    public void clickCheckout() throws InterruptedException {
    	Thread.sleep(4000);
        driver.findElement(checkoutButton).click();
    }
}
