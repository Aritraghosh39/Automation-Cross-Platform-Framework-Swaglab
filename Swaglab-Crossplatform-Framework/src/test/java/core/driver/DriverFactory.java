package core.driver;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import core.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DriverFactory {

	private DriverFactory() {

	}

	public static void initializeDriver(Platform platform, Browser browser) {
		WebDriver driver = null;

		try {

			switch (platform) {
			case WEB:
				driver = createLocalWebDriver(browser);

				break;
			case MOBILE_WEB:

				break;
			case NATIVE_ANDROID:

				break;

			default:
				break;
			}

		} catch (Exception e) {
			// TODO: handle exception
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

	// helper method for mobile web
//	private static WebDriver createAppiumDriver(Platform platform, Browser browser) throws Exception {
//
//		URL url = new URL(ConfigReader.getURL());
//		UiAutomator2Options options = new UiAutomator2Options().setPlatformName("Android")
//				.setDeviceName(ConfigReader.getAndriodDeviceName()).setAutomationName("UiAutomator2");
//		switch (platform) {
//		case NATIVE_ANDROID:
//			options.setApp(ConfigReader.getNativeAppPath());
//			return new AppiumDriver(options);
//
//		case MOBILE_WEB:
//			
//			return new AppiumDriver(url, options);
//
//		default:
//			throw new RuntimeException("Invalid platform for Appium: " + platform);
//		}
//
//	}
	
	// src/test/java/core/driver/DriverFactory.java

	private static WebDriver createAppiumDriver(Platform platform, Browser browser) throws MalformedURLException {
	    URL appiumServerURL = new URL(ConfigReader.getURL()); 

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
	        // Set browser capability (assuming your Browser enum provides the lowercase name)
	        caps.withBrowserName(browser.getName()); 
	    } else {
	        throw new IllegalArgumentException("Invalid platform for Appium driver: " + platform);
	    }

	    // Instantiation
	    return new AndroidDriver(appiumServerURL, caps);
	}

}
