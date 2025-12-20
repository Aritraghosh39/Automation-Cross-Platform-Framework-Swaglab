package pages;

import org.openqa.selenium.WebDriver;

import core.driver.DriverContext;
import core.driver.Platform;
import pages.android.AndroidLoginPage;
import pages.pomInterfaces.ILoginPage;
import pages.web.WebLoginPage;

/**The PageObjectManager.java is the strategy selector. 
 * It reads the current platform from the ConfigReader (which was read by the Hooks)
 * and returns the correct implementation of the interface.
 * 
 * @author ritwiK
 * 
 * */
public class PageObjectManager {
	
	// This ensures each thread stores its own unique Platform value.
	private static ThreadLocal<Platform> PLATFORM_THREAD_LOCAL=new ThreadLocal<>();
	
	private PageObjectManager() {
		// TODO Auto-generated constructor stub
	}
	
	
	//to be called from Hooks for each thread
	public static void setPlatform(Platform platform) {
		PLATFORM_THREAD_LOCAL.set(platform);
	}
	
	
	public static Platform getPlatform() {
		Platform platform=PLATFORM_THREAD_LOCAL.get();
		if (platform==null) {
			throw new IllegalStateException("No platform seted for current thread");
		}
		return platform;
	}
	
    /**
     * Returns the correct ILoginPage implementation based on the current thread's platform.
     * 
     */
	public static ILoginPage getILoginPage() {
		WebDriver driver=DriverContext.getDriver();	
		if(getPlatform()==Platform.WEB || getPlatform()==Platform.MOBILE_WEB) {
			System.out.println(" Crateing WEB "+driver.hashCode());
			return new WebLoginPage(driver);
			
		}
		else if (getPlatform()==Platform.NATIVE_ANDROID)
			return new AndroidLoginPage(driver);	
		else 
			throw new IllegalStateException("Unsupported platform: " + getPlatform());
	}
	
	public static void cleanUp() {
		PLATFORM_THREAD_LOCAL.remove();
	}
	
	

}
