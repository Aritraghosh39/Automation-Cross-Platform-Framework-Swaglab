package core.hooks;

import core.config.ConfigReader;
import core.driver.Browser;
import core.driver.DriverContext;
import core.driver.DriverFactory;
import core.driver.Platform;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.PageObjectManager;

public class SetupTeardownHooks {
	
	@Before
	public void setUp() {
		Platform platform=ConfigReader.getPlatformName();
		Browser browser=ConfigReader.getBrowser();
		
		//1. Initialize the Driver (that stores driver in ThreadLocal)
		DriverFactory.initializeDriver(platform, browser);
		
		//Initialize the PageObjectManager (that stores platform in ThreadLocal)
		PageObjectManager.setPlatform(platform);

		
	}
	
	@After
	public void tearDwn() {
		DriverContext.quiteDriver();
		PageObjectManager.cleanUp();
	}

}
