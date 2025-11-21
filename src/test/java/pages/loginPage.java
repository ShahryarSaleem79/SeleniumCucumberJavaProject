package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	
	protected WebDriver driver;
	
	@FindBy(name="username")
	@CacheLookup
	WebElement usernameTextBox;
	@FindBy(name="password")
	@CacheLookup
	WebElement passwordTextBox;
	@FindBy(id="submit")
	@CacheLookup
	WebElement loginButton;
	@FindBy(linkText="Log out")
	@CacheLookup
	WebElement logoutButton ;
	@FindBy(tagName="a")
	List<WebElement> myLinks;
	
	public loginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//Webelement Actions
	//Enter username
	public void enteruserName(String userName) {
		usernameTextBox.clear();
		usernameTextBox.sendKeys(userName);
	}
	
	//Action: Enter Password
	public void enterPassword(String Password) {
		passwordTextBox.clear();
		passwordTextBox.sendKeys(Password);
	}
	
	//Action: Click on Login Button
	public void clickLoginButton() {
		loginButton.click();
	}
	
	public void checkLogoutButton() {
		logoutButton.isDisplayed();
	}
	public void listofLinks() {
		for (WebElement link: myLinks) {
			System.out.println(link.getText());
		}
	}
	
	}
	
	
	
	
	

