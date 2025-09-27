package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pageObjects.LoginPage;
import utils.ConfigReader;

import static org.junit.Assert.assertTrue;

public class LoginSteps {

	WebDriver driver = Hooks.driver;
	LoginPage loginPage = new LoginPage(driver);

	@Given("I am on the login page")
	public void openApp() {
		driver.get(ConfigReader.get("baseUrl"));
	}

	@When("I login with username {string} and password {string}")
	public void login(String username, String password) throws InterruptedException {
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
		loginPage.clickLogin();
	}

	@Then("I see the Products page")
	public void verifyProductsPage() {
		assertTrue(driver.getTitle().contains("Swag Labs"));
	}
}
