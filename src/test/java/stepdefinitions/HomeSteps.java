package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.HomePage;

public class HomeSteps extends DriverSetup {

	private HomePage homePage;

	public HomeSteps() {
		this.homePage = new HomePage(Hooks.getDriver());
	}

	@Given("user opens Flipkart application")
	public void user_opens_flipkart_application() {
		DriverSetup.driver.get("https://www.flipkart.com");
		homePage = new HomePage(DriverSetup.driver);
		System.out.println("Flipkart application opened");
	}

	@Then("home page should load successfully")
	public void home_page_should_load_successfully() {
		Assert.assertTrue(homePage.isHomePageLoaded(), "Home page did not load successfully");
	}

	@Then("login popup should be displayed")
	public void login_popup_should_be_displayed() {
		Assert.assertTrue(homePage.isLoginPopupDisplayed(), "Login popup validation failed");
	}

	@Then("user should remain on home page")
	public void user_should_remain_on_home_page() {
		Assert.assertTrue(homePage.isSearchBoxVisible(), "User is not on home page");
	}

	@Then("search box should be visible")
	public void search_box_should_be_visible() {
		Assert.assertTrue(homePage.isSearchBoxVisible(), "Search box is not visible");
	}

	@Then("category section should be visible")
	public void category_section_should_be_visible() {
		Assert.assertTrue(homePage.isCategorySectionVisible(), "Category section is not visible");
	}

	@Then("banner section should be visible")
	public void banner_section_should_be_visible() {
		Assert.assertTrue(homePage.isBannerSectionVisible(), "Banner section is not visible");
	}
}
