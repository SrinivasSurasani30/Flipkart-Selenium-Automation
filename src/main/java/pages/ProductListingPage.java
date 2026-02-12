package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductListingPage {

	private WebDriver driver;
	private WebDriverWait wait;

	public ProductListingPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
	}

	private By loginCloseBtn = By.xpath("//button[contains(text(),'✕')]");
	private By productCards = By.xpath("//div[@data-id]");

	public void openProductListingPage() {
		driver.get("https://www.flipkart.com/search?q=mobiles");
		closeLoginPopup();
		scrollPage();
		waitForProducts();
	}

	private void closeLoginPopup() {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(loginCloseBtn)).click();
		} catch (Exception ignored) {
		}
	}

	private void scrollPage() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");
	}

	public void waitForProducts() {
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCards));
	}

	public boolean areProductsDisplayed() {
		return driver.findElements(productCards).size() > 0;
	}

	public void applyFilter() {
		String url = driver.getCurrentUrl();
		if (!url.contains("sort")) {
			driver.navigate().to(url + "&sort=price_asc");
		}
		scrollPage();
		waitForProducts();
	}

	public boolean isFilterApplied() {
		return driver.getCurrentUrl().contains("sort");
	}

	public void clearAllFilters() {
		driver.navigate().refresh();
		closeLoginPopup();
		scrollPage();
		waitForProducts();
	}

	public boolean areFiltersCleared() {
		return !driver.getCurrentUrl().contains("sort");
	}

	public void clickFirstProduct() {
		waitForProducts();

		driver.findElements(productCards).get(0).click();
	}

}
