package StepDefinitions;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import pages.loginPage;


public class LoginSteps {
	
	protected WebDriver driver = null;
	loginPage login;//delcaring as class variable so not to use again and again
	
	@Before("@smoketest")
	public void browsersetUp() {
		System.out.println("I am inside browser setup");
		System.setProperty("webdriver.chrome.driver","D:/eclipse-workspace/CucumberJava/src/test/resources/drivers/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}
	@After("@smoketest")
	public void teardown() {
		System.out.println("Closing the browser");
		driver.close();
		driver.quit();
	}
	
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
		System.out.println("Inside Step - User is on the login page");
	}

	@When("user enters username and password")
	public void user_enters_username_and_password() {
		System.out.println("Inside Step - User enters username and password");
		driver.get("https://practicetestautomation.com/practice-test-login/");
		login = new loginPage(driver);
		login.enteruserName("student");
		login.enterPassword("Password123");
		login.listofLinks();
	}

	@And("clicks on login button")
	public void clicks_on_login_button() {
		System.out.println("Inside Step - User clicks login button");
		login = new loginPage(driver);
		login.clickLoginButton();
	}

	@Then("user navigates to homepage")
	public void user_navigates_to_homepage() {
		System.out.println("Inside Step - user is on the homepage");
		System.out.println(driver.getTitle());
		login = new loginPage(driver);
		login.checkLogoutButton();
	}





}
