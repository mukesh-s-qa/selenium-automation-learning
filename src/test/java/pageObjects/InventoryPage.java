package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class InventoryPage {

	WebDriver driver;

	private By productNames = By.className("inventory_item_name");
	private By cartButton = By.xpath("//a[@data-test='shopping-cart-link']");

	public InventoryPage(WebDriver driver){
		this.driver = driver;
	}

	// Method: Get all product names
	public List<WebElement> getAllProducts() {
		return driver.findElements(productNames);
	}

	// Method: Select product based on user input
	public void selectProduct(String productName) {
		List<WebElement> products = getAllProducts();

		for (WebElement product : products) {
			if (product.getText().equalsIgnoreCase(productName)) {
				// Navigate relative to this product row
				WebElement addButton = product
						.findElement(By.xpath("./ancestor::div[@class='inventory_item']//button"));
				addButton.click();
				break;
			}
		}
	}

	// Method: Click Cart button
	public void clickCartButton() {
		driver.findElement(cartButton).click();
	}
}
