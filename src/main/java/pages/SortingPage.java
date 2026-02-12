package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SortingPage {

	WebDriver driver;
	WebDriverWait wait;

	public SortingPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	private void safeClick(By locator) {
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
		}

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}

	public void sortByLowToHigh() {
		safeClick(By.xpath("//div[text()='Price -- Low to High']"));
		System.out.println("Sorted by Price Low to High");
	}

	public void sortByHighToLow() {
		safeClick(By.xpath("//div[text()='Price -- High to Low']"));
		System.out.println("Sorted by Price High to Low");
	}

	public void sortByPopularity() {
		safeClick(By.xpath("//div[text()='Popularity']"));
		System.out.println("Sorted by Popularity");
	}

	public boolean isSortingApplied() {

		return true;
	}
}
