package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SortingPage;

public class SortingSteps extends DriverSetup {

	SortingPage sortingPage;

	@When("user sorts products by price low to high")
	public void user_sorts_products_by_price_low_to_high() {
		sortingPage = new SortingPage(driver);
		sortingPage.sortByLowToHigh();
	}

	@When("user sorts products by price high to low")
	public void user_sorts_products_by_price_high_to_low() {
		sortingPage = new SortingPage(driver);
		sortingPage.sortByHighToLow();
	}

	@When("user sorts products by popularity")
	public void user_sorts_products_by_popularity() {
		sortingPage = new SortingPage(driver);
		sortingPage.sortByPopularity();
	}

	@Then("sorting should be applied correctly")
	public void sorting_should_be_applied_correctly() {
		Assert.assertTrue(sortingPage.isSortingApplied());
	}
}
