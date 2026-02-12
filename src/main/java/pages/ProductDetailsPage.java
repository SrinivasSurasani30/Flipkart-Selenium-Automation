package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailsPage {

	WebDriver driver;
	WebDriverWait wait;

	public ProductDetailsPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// Click first product
	public void clickFirstProduct() {

		wait.until(ExpectedConditions.urlContains("flipkart.com"));

		By products = By.xpath("//a[contains(@href,'/p/')]");

		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(products));

		WebElement firstProduct = driver.findElements(products).get(0);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProduct);
	}

	public boolean isProductTitleDisplayed() {

		wait.until(ExpectedConditions.urlContains("/p/"));

		By productTitle = By.xpath("(//div[string-length(normalize-space()) > 10 and not(contains(text(),'₹'))])[1]");

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).isDisplayed();
	}

	public boolean isProductPriceDisplayed() {

		wait.until(ExpectedConditions.urlContains("/p/"));

		By productPrice = By.xpath("//*[contains(normalize-space(),'₹')]");

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).isDisplayed();
	}

	public boolean areProductImagesDisplayed() {

		By productImage = By.xpath("//img[contains(@src,'rukminim2')]");

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productImage)).isDisplayed();
	}

	public boolean isProductDescriptionVisible() {

		wait.until(ExpectedConditions.urlContains("/p/"));

		By productHighlights = By.xpath("//div[normalize-space()='Product highlights']");

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productHighlights)).isDisplayed();
	}

}
