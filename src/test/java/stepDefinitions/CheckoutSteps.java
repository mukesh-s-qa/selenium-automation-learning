package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pageObjects.CheckoutPage;

import static org.junit.Assert.assertTrue;

public class CheckoutSteps {

    WebDriver driver = Hooks.driver;
    CheckoutPage checkoutPage = new CheckoutPage(driver);

    @When("I enter checkout information {string} {string} {string}")
    public void enterCheckoutInfo(String First_Name, String Last_Name,String Zip_Code) {
        checkoutPage.enterCheckoutInfo(First_Name, Last_Name, Zip_Code);
        checkoutPage.finishCheckout();
    }

    @Then("I should see the order completion message")
    public void verifyCompletionMessage() {
        String msg = checkoutPage.getCompletionMessage();
        assertTrue(msg.contains("Thank you"));
    }
}
