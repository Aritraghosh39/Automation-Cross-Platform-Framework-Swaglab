package core.driver;

import java.net.MalformedURLException;
import java.net.URL;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import core.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DriverFactory {

	private static Logger logger=LogManager.getFormatterLogger(DriverFactory.class);
	private DriverFactory() {

	}

	public static void initializeDriver(Platform platform, Browser browser) {
	WebDriver driver = null;
		try {
			switch (platform) {
			case WEB:
				driver = createLocalWebDriver(browser);
				DriverContext.setDriver(driver);
				break;
			case MOBILE_WEB:
				//in case of mobile web browser type is shared
				driver=createAppiumDriver(platform, browser);
				DriverContext.setDriver(driver);
				break;
			case NATIVE_ANDROID:
				//in case of native android browser is not use. browser=null
				driver=createAppiumDriver(platform, null);
				DriverContext.setDriver(driver);
				break;

			default:
				logger.error("No platform found. /UNABLE TO SET UP DRIVER FROM DRIVER_FACTORY ");
				break;
			}

		} catch (Exception e) {
			logger.error("UNABLE TO SET UP DRIVER FROM DRIVER_FACTORY");
			e.printStackTrace();
		}

	}

	// Helper method to create Selenium WebDriver
	private static WebDriver createLocalWebDriver(Browser browser) {
		WebDriver driver = null;
		try {

			switch (browser) {
			case CHROME:
				ChromeOptions chromeOptions = new ChromeOptions();
				// Disables browser notifications like “Allow/Block”
				chromeOptions.addArguments("--disable-notifications");
				// Opens browser in maximized mode
				chromeOptions.addArguments("--start-maximized");
				// Required for ChromeDriver v111+ to avoid connection errors
				chromeOptions.addArguments("--remote-allow-origins=*");
				driver = new ChromeDriver(chromeOptions);
				break;
			case EDGE:

				break;
			case FIREFOX:

				break;

			default:
				break;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return driver;
	}

	/*
	 * Method to create Appiun driver
	 * 
	 * 
	 * */
	private static WebDriver createAppiumDriver(Platform platform, Browser browser) throws MalformedURLException {
	    URL appiumServerURL = new URL(ConfigReader.getAppiumServerURL()); 

	    // Instantiate the specific options class
	    UiAutomator2Options caps = new UiAutomator2Options()
	        // Use type-safe setters for required capabilities
	        .setPlatformName("Android")
	        .setAutomationName("UiAutomator2") // Best practice
	        .setDeviceName(ConfigReader.getAndriodDeviceName()); 

	    if (platform == Platform.NATIVE_ANDROID) {
	        // Set app-specific capabilities
	        caps.setApp(ConfigReader.getNativeAppPath()) 
	            .setAppPackage("com.saucelabs.mydemoapp.android")
	            .setAppActivity("com.saucelabs.mydemoapp.android.MainActivity");
	        
	    } else if (platform == Platform.MOBILE_WEB) {
	        // Set browser capability
	        caps.withBrowserName(browser.getName().toLowerCase()); 
	    } else {
	        throw new IllegalArgumentException("Invalid platform for Appium driver: " + platform);
	    }

	    // Instantiation
	    return new AndroidDriver(appiumServerURL, caps);
	}

}
