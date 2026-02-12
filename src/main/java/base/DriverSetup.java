package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSetup {

	public static WebDriver driver;

	public void initializeDriver() {

		if (driver != null)
			return;

		String browser = ConfigLoader.get("browser");
		String headless = ConfigLoader.get("headless");

		ChromeOptions options = new ChromeOptions();

		if ("true".equalsIgnoreCase(headless)) {
			options.addArguments("--headless=new");
		}

		options.addArguments("--window-size=1920,1080");
		options.addArguments("--disable-gpu");
		options.addArguments("--remote-allow-origins=*");

		driver = new ChromeDriver(options);
		driver.manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigLoader.get("implicitWait"))));
	}

	public static WebDriver getDriver() {
		return driver;
	}

	public void quitDriver() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}
