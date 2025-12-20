package core.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import core.driver.Browser;
import core.driver.Platform;


public class ConfigReader {

	private static String getProperty(String key) {
		Properties prop = new Properties();
		try {
			FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
			prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop.getProperty(key);
	}

	public static Platform getPlatformName() {
		Platform platform = null;
		try {
			platform = Platform.valueOf(getProperty("platform.name").trim().toUpperCase());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return platform;
	}

	public static Browser getBrowser() {
		Browser browser = null;
		try {
			browser = Browser.valueOf(getProperty("browser.name").toUpperCase());
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return browser;
	}
	
	public static String getURL() {
		try {
			return getProperty("URL");
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static String getAppiumServerURL() {
		try {
			return getProperty("AppiumServerURL");
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static String getAndriodDeviceID() {
		try {
			return getProperty("AnriodDevice.id");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return null;
		}
	}
	
	public static String getAndriodDeviceName() {
		try {
			return getProperty("AnriodDevice.name");
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public static String getNativeAppPath() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
