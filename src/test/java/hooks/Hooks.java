package hooks;

import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends DriverSetup {

	@Before
	public void setUp() {
		initializeDriver();
		driver.get(base.ConfigLoader.get("baseUrl"));
	}

	@After
	public void tearDown() {
		quitDriver();
	}
}
