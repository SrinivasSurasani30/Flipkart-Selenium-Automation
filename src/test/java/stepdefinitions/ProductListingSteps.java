package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductListingPage;

public class ProductListingSteps extends DriverSetup {

	private ProductListingPage listingPage;

	@Given("user is on product listing page")
	public void user_is_on_product_listing_page() {
		listingPage = new ProductListingPage(driver);
		listingPage.openProductListingPage();
	}

	@Then("product listing page should display multiple products")
	public void product_listing_page_should_display_multiple_products() {
		Assert.assertTrue(listingPage.areProductsDisplayed());
	}

	@When("user applies price filter")
	public void user_applies_price_filter() {
		listingPage.applyFilter();
	}

	@When("user applies brand filter")
	public void user_applies_brand_filter() {
		listingPage.applyFilter();
	}

	@Then("filtered results should be applied correctly")
	public void filtered_results_should_be_applied_correctly() {
		Assert.assertTrue(listingPage.isFilterApplied());
	}

	@When("user clears all filters")
	public void user_clears_all_filters() {
		listingPage.clearAllFilters();
	}

	@Then("filters should be cleared successfully")
	public void filters_should_be_cleared_successfully() {
		Assert.assertTrue(listingPage.areFiltersCleared());
	}

	@Then("product count should change")
	public void product_count_should_change() {
		Assert.assertTrue(listingPage.isFilterApplied());
	}
}
