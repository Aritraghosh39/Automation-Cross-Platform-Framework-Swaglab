package core.driver;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;




/**
 * Manages the WebDriver instance using ThreadLocal to ensure thread safety
 * during parallel execution (TestNG scenarios running concurrently).
 * * Each execution thread will have its own independent WebDriver instance.
 * @author Ritwik & Aritra
 * @see readme.md
 */
public final class DriverContext {
	
	 /* ThreadLocal object to hold the WebDriver instance for each individual thread.
      *The type is WebDriver because both Selenium WebDriver and AppiumDriver 
       classes extend WebDriver.
     * 
     */
	private static ThreadLocal<WebDriver> THREAD_LOCAL_DRIVER_INSTANCES=new ThreadLocal<WebDriver>();
	
	//need to replace with log4j
	//private static final Logg
	private static Logger logger=LogManager.getLogger(DriverContext.class);
	
	//Singleton Design Pattern
	private DriverContext() {}
	
	public static void setDriver(WebDriver driver) {
		THREAD_LOCAL_DRIVER_INSTANCES.set(driver);
	}
	
	public static WebDriver getDriver() {
		WebDriver driver=THREAD_LOCAL_DRIVER_INSTANCES.get();
		if (driver==null) {
			throw new IllegalStateException("WebDriver is not initialized for the current thread. " +
                    "Ensure DriverFactory.initializeDriver() was called.");
		}
		return driver;
	}	
	
	public static void quiteDriver() {
		WebDriver driver=THREAD_LOCAL_DRIVER_INSTANCES.get();
		if (driver!=null) {
			try {
				driver.quit();
			} catch (Exception e) {
				logger.error("Unable to quite diver");
				e.printStackTrace();
			}finally {
				THREAD_LOCAL_DRIVER_INSTANCES.remove();
			}
			
		}
	}
	
	
	//TAKE SCREENSHOT NEED TO DEVELOP HERE
	

}
