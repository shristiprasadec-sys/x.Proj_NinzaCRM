package org.ninzacrm.object.repository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v136.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	//declaration
	@FindBy (xpath="//input[@id='username']")
	private WebElement UsernameTextField;

	@FindBy (xpath="//input[@id='inputPassword']")
	private WebElement PasswordTextField;

	@FindBy (xpath="//button[@type='submit']")
	private WebElement SignInButton;

	//initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}
	//getters

	public WebElement getUsernameTextField() {
		return UsernameTextField;
	}

	public WebElement getPasswordTextField() {
		return PasswordTextField;
	}

	public WebElement getSignInButton() {
		return SignInButton;
	}


	//method for scenarios
	public void login(String username,String password) {
		UsernameTextField.sendKeys(username);
		PasswordTextField.sendKeys(password);
		SignInButton.click();
		
	}
}
	
