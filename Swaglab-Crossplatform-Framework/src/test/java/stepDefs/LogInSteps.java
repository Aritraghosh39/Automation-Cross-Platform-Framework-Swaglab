package stepDefs;

import org.openqa.selenium.WebDriver;

import core.driver.DriverContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.PageObjectManager;
import pages.pomInterfaces.ILoginPage;

public class LogInSteps {
	WebDriver driver=DriverContext.getDriver();
	ILoginPage loginPage=PageObjectManager.getILoginPage();

    @Given("User is in LogIn page")
    public void user_is_in_login_page() {
    	loginPage.navigateToLoginPage();
        
    }

    @Given("User enter correct username and password")
    public void user_enter_correct_username_and_password() {
    	loginPage.enterUsername("standard_user");
    	loginPage.enterPassword("secret_sauce");
        
    }

    @When("User Click the login Button")
    public void user_click_the_login_button() {
       loginPage.logInClick();
    }

    @Then("User succesfuly loged in and landed to home page")
    public void user_succesfuly_loged_in_and_landed_to_home_page() throws InterruptedException {
        Thread.sleep(5000);
    }

}
