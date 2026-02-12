package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.ProductDetailsPage;

public class ProductDetailsSteps {

	ProductDetailsPage productPage = new ProductDetailsPage(DriverSetup.getDriver());

	@And("user clicks on a product")
	public void user_clicks_on_a_product() {
		productPage.clickFirstProduct();
	}

	@Then("product title should be displayed")
	public void product_title_should_be_displayed() {
		Assert.assertTrue(productPage.isProductTitleDisplayed(), "Product title not displayed");
	}

	@Then("product price should be displayed")
	public void product_price_should_be_displayed() {
		Assert.assertTrue(productPage.isProductPriceDisplayed(), "Product price not displayed");
	}

	@Then("product images should be displayed")
	public void product_images_should_be_displayed() {
		Assert.assertTrue(productPage.areProductImagesDisplayed(), "Product images not displayed");
	}

	@Then("product description should be visible")
	public void product_description_should_be_visible() {
		Assert.assertTrue(productPage.isProductDescriptionVisible(), "Product description not visible");
	}
}
