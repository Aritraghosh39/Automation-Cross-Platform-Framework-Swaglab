package pages.web;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import core.config.ConfigReader;
import pages.pomInterfaces.ILoginPage;

/**
 * @author ritwik
 * @implNote This POM is designed for Desktop Web 
 * 
 * */
public class WebLoginPage implements ILoginPage{
	WebDriver driver=null;
	
	@FindBy(id ="user-name")
	WebElement userNameEle;
	@FindBy(id="password")
	WebElement passwordEle;
	@FindBy(id = "login-button")
	WebElement logInEle;
	
	public WebLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@Override
	public void navigateToLoginPage() {
		System.out.println(driver.hashCode());
		driver.get(ConfigReader.getURL());	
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
