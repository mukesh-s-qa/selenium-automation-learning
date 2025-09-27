package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pageObjects.InventoryPage;

public class InventorySteps {

    WebDriver driver = Hooks.driver;
    InventoryPage inventoryPage = new InventoryPage(driver);

    @When("I add product {string} to the cart")
    public void i_add_product_to_cart(String productName) {
        inventoryPage.selectProduct(productName);
    }

    @When("I go to the cart")
    public void i_go_to_the_cart() {
        inventoryPage.clickCartButton();
    }
}
