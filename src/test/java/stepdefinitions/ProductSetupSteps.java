package stepdefinitions;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.DriverSetup;
import io.cucumber.java.en.Given;

public class ProductSetupSteps {

	WebDriver driver = DriverSetup.getDriver();

	@Given("User launches Flipkart application")
	public void user_launches_flipkart_application() {
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
	}

	@Given("User closes login popup")
	public void user_closes_login_popup() {
		try {
			driver.findElement(By.className("b3wTlE")).click();
		} catch (Exception e) {
			// popup not displayed
		}
	}

	@Given("User searches for {string}")
	public void user_searches_for(String product) {
		driver.findElement(By.name("q")).sendKeys(product);
		driver.findElement(By.name("q")).submit();
	}

	@Given("User selects the first product")
	public void user_selects_the_first_product() {
		driver.findElement(By.xpath("(//div[contains(@class,'QSCKDh')])[1]")).click();
	}

	@Given("User switches to product window")
	public void user_switches_to_product_window() {

		String mainWindow = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {
			if (!window.equals(mainWindow)) {
				driver.switchTo().window(window);
			}
		}
	}
}
