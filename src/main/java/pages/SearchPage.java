package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

	WebDriver driver;
	WebDriverWait wait;

	By searchBox = By.name("q");
	By productList = By.cssSelector("div[data-id]");
	By productTitles = By.cssSelector("div._4rR01T, a.s1Q9rs");

	public SearchPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public ProductDetailsPage selectFirstProduct() {
		// Close login popup if present
		try {
			WebElement closeBtn = driver.findElement(By.className("b3wTlE"));
			closeBtn.click();
		} catch (Exception ignored) {
			// Popup not present, continue
		}

		// Wait until the first product link is clickable
		WebElement firstProduct = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[contains(@href,'/p/')])[1]")));

		// Click the product
		firstProduct.click();

		// Switch to the new product tab/window
		for (String handle : driver.getWindowHandles()) {
			driver.switchTo().window(handle);
		}

		return new ProductDetailsPage(driver);
	}

	public void searchForProduct(String product) {
		driver.findElement(searchBox).clear();
		driver.findElement(searchBox).sendKeys(product);
		driver.findElement(searchBox).sendKeys(Keys.ENTER);
	}

	public boolean isSearchInputCorrect(String expected) {
		String value = driver.findElement(searchBox).getAttribute("value");
		return value.equalsIgnoreCase(expected);
	}

	public boolean isSearchResultsDisplayed() {
		return driver.findElements(productList).size() > 0;
	}

	public boolean isKeywordPresent(String keyword) {
		List<WebElement> titles = driver.findElements(productTitles);
		for (WebElement title : titles) {
			if (!title.getText().toLowerCase().contains(keyword.toLowerCase())) {
				return false;
			}
		}
		return true;
	}

	public boolean areResultsDisplayed() {
		return driver.findElements(productList).size() > 1;
	}

	public boolean isSearchResultsPageDisplayed() {
		return isSearchResultsDisplayed();
	}

	public void searchProduct(String product) {
		searchForProduct(product);
	}

	public boolean isKeywordPresentInResults(String keyword) {
		return isKeywordPresent(keyword);
	}

	public void clickFirstProduct() {
		driver.findElements(productList).get(0).click();
	}

	public int getResultCount() {
		return driver.findElements(productList).size();
	}
}
