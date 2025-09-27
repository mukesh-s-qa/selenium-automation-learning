package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pageObjects.CartPage;


import org.junit.Assert;

public class CartSteps {

	WebDriver driver = Hooks.driver;
	CartPage cartPage = new CartPage(driver);

	@Then("I should see the product {string} in the cart")
	public void verifyProductInCart(String productName) {
	    Assert.assertTrue(
	        "Product found in cart: " + productName,
	        cartPage.verifyProductInCart(productName));
	}

	@When("I proceed to checkout")
	public void clickCheckout() throws InterruptedException {
		cartPage.clickCheckout();
	}

}
