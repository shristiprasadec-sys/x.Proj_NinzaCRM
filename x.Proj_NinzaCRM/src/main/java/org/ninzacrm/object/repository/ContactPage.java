package org.ninzacrm.object.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {

	//declaration

	@FindBy (xpath = "//a[text()='Contacts']")
	private WebElement ContactLink;

	@FindBy (xpath = "//input[@type='text']")
	private WebElement TargetContactIDSearch;

	@FindBy (xpath = "//button[@class='btn btn-info']")
	private WebElement TargetCreateContactButton;

	//initialization
	public ContactPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//getter
	
	public WebElement getContactLink() {
		return ContactLink;
	}

	public WebElement getTargetContactIDSearch() {
		return TargetContactIDSearch;
	}

	public WebElement getTargetCreateContactButton() {
		return TargetCreateContactButton;
	}

	public WebElement getCreateContact() {
		// TODO Auto-generated method stub
		return null;
	}
}	