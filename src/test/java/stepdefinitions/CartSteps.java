package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;

public class CartSteps {

	CartPage cartPage = new CartPage(DriverSetup.getDriver());
	String initialQuantity;

	@Given("Product is already added to cart")
	public void product_is_already_added_to_cart() {
		cartPage.clickAddToCart();
		cartPage.openCartPage();
	}

	@Given("Cart is empty")
	public void cart_is_empty() {

		// Navigate to cart page
		cartPage.openCartPage();

		// If product exists → remove it
		if (!cartPage.isCartEmpty()) {
			cartPage.removeProduct();
		}
	}

	@When("User clicks on Add to Cart button")
	public void user_clicks_on_add_to_cart_button() {
		cartPage.clickAddToCart();
	}

	@When("User increases the product quantity")
	public void user_increases_the_product_quantity() {
		initialQuantity = cartPage.getQuantityValue();
		cartPage.increaseQuantity();
	}

	@When("User decreases the product quantity")
	public void user_decreases_the_product_quantity() {

		int currentQty = Integer.parseInt(cartPage.getQuantityValue());

		// If quantity is 1, first increase to enable minus
		if (currentQty == 1) {
			cartPage.increaseQuantity();
		}

		initialQuantity = cartPage.getQuantityValue();
		cartPage.decreaseQuantity();
	}

	@When("User removes the product from cart")
	public void user_removes_the_product_from_cart() {
		cartPage.removeProduct();
	}

	@Then("User should be navigated to Cart page")
	public void user_should_be_navigated_to_cart_page() {
		Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page is not displayed");
	}

	@Then("Product should be added successfully")
	public void product_should_be_added_successfully() {
		Assert.assertTrue(cartPage.isProductAdded(), "Product not added to cart");
	}

	@Then("Cart item count should be updated")
	public void cart_item_count_should_be_updated() {
		Assert.assertTrue(cartPage.isCartItemCountUpdated(), "Cart item count not updated");
	}

	@Then("Product quantity should be increased")
	public void product_quantity_should_be_increased() {
		String updatedQuantity = cartPage.getQuantityValue();
		Assert.assertNotEquals(updatedQuantity, initialQuantity, "Quantity not increased");
	}

	@Then("Product quantity should be decreased")
	public void product_quantity_should_be_decreased() {
		String updatedQuantity = cartPage.getQuantityValue();
		Assert.assertNotEquals(updatedQuantity, initialQuantity, "Quantity not decreased");
	}

	@Then("Product should be removed successfully")
	public void product_should_be_removed_successfully() {
		Assert.assertTrue(cartPage.isCartEmpty(), "Product not removed from cart");
	}

	@Then("Empty cart message should be displayed")
	public void empty_cart_message_should_be_displayed() {
		Assert.assertTrue(cartPage.isCartEmpty(), "Empty cart message not displayed");
	}
}
