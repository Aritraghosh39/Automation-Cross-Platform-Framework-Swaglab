package core.driver;

import org.openqa.selenium.WebDriver;

public class DriverContext {
	
	static WebDriver driver=null;
	
	protected static void setDriver(WebDriver d) {
		driver=d;
		
	}

}
