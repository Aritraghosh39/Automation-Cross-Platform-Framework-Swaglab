package pages.android;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.AppiumDriver;
import pages.pomInterfaces.ILoginPage;

public class AndroidLoginPage implements ILoginPage {

	AppiumDriver driver;
	
	@FindBy(id ="user-name")
	WebElement userNameEle;
	@FindBy(id="password")
	WebElement passwordEle;
	@FindBy(id = "login-button")
	WebElement logInEle;
	
	public AndroidLoginPage(WebDriver driver) {
		driver=this.driver;
		PageFactory.initElements(driver, this);
	}
	
	@Override
	public void navigateToLoginPage() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void enterUsername(String uNameStr) {
		userNameEle.sendKeys(uNameStr);
	}
	
	@Override
	public void enterPassword(String passwordStr){
		passwordEle.sendKeys(passwordStr);
	}
	
	@Override
	public void logInClick() {
		logInEle.click();
	}
}
