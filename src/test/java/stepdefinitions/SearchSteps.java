package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;

public class SearchSteps extends DriverSetup {

	SearchPage searchPage;

	@Given("user is on Flipkart home page")
	public void user_is_on_flipkart_home_page() {
		// driver is already initialized by Hooks
		searchPage = new SearchPage(driver);
	}

	@When("user searches for {string}")
	public void user_searches_for(String product) {
		searchPage.searchForProduct(product);
	}

	@When("user searches for a valid product")
	public void user_searches_for_a_valid_product() {
		searchPage = new SearchPage(DriverSetup.driver);
		searchPage.searchForProduct("laptop"); // or any default product
	}

	@When("user closes login popup")
	public void user_closes_login_popup() {
		try {
			WebElement closeBtn = DriverSetup.driver.findElement(By.xpath("//button[contains(text(),'✕')]"));
			closeBtn.click();
		} catch (Exception ignored) {
		}
	}

	@Then("search input should contain {string}")
	public void search_input_should_contain(String product) {
		Assert.assertTrue(searchPage.isSearchInputCorrect(product));
	}

	@Then("search results page should be displayed")
	public void search_results_page_should_be_displayed() {
		Assert.assertTrue(searchPage.isSearchResultsPageDisplayed());
	}

	@Then("search results should contain {string}")
	public void search_results_should_contain(String keyword) {
		Assert.assertTrue(searchPage.isKeywordPresentInResults(keyword));
	}

	@Then("multiple products should be displayed")
	public void multiple_products_should_be_displayed() {
		Assert.assertTrue(searchPage.areResultsDisplayed());
	}

	@Then("user should be able to click a product")
	public void user_should_be_able_to_click_a_product() {
		searchPage.clickFirstProduct();
	}
}
