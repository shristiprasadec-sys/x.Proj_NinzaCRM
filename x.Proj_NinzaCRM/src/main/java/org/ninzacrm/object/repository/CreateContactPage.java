package org.ninzacrm.object.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {

	//declaration
	@FindBy (xpath = "//input[@name='organizationName']")
	private WebElement OrganizationTextField;

	@FindBy (xpath = "//input[@name='title']")
	private WebElement TitleTextField;

	@FindBy (xpath = "//input[@name='department']")
	private WebElement DepartmentTextField;

	@FindBy (xpath = "//input[@name='officePhone']")
	private WebElement OfficePhoneTextField;

	@FindBy (xpath = "//input[@name='contactName']")
	private WebElement ContactNameTextField;

	@FindBy (xpath = "//input[@name='mobile']")
	private  WebElement MobileTextField;

	@FindBy (xpath = "//input[@name='email']")
	private WebElement EmailTextField;

	@FindBy (xpath = "//div[@class='form-group']//div//button[@type='button']//*[name()='svg']")
	private WebElement CampaignPlusIcon;

	@FindBy (xpath = "//button[contains(text(),'✖︎')]")
	private WebElement TossMessageCloseIconForContact;

	@FindBy (xpath = "//button[@class='btn btn-info']")
	private WebElement CreateContactButton;

	@FindBy (xpath = "//div[@class='Toastify__toast-body']")
	private WebElement TossMessageForContact;

	@FindBy (xpath = "(//button[@onclick=selectCampaign('CAM09243', 'ShwetaRVarpe')]")
	private WebElement SelectCampaignChildWindow;
	
	//Initialization
	public CreateContactPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//getter
	
	public WebElement getOrganizationTextField() {
		return OrganizationTextField;
	}

	public WebElement getTitleTextField() {
		return TitleTextField;
	}

	public WebElement getDepartmentTextField() {
		return DepartmentTextField;
	}

	public WebElement getOfficePhoneTextField() {
		return OfficePhoneTextField;
	}

	public WebElement getContactNameTextField() {
		return ContactNameTextField;
	}

	public WebElement getMobileTextField() {
		return MobileTextField;
	}

	public WebElement getEmailTextField() {
		return EmailTextField;
	}

	public WebElement getCampaignPlusIcon() {
		return CampaignPlusIcon;
	}

	public WebElement getTossMessageCloseIconForContact() {
		return TossMessageCloseIconForContact;
	}

	public WebElement getCreateContactButton() {
		return CreateContactButton;
	}

	public WebElement getTossMessageForContact() {
		return TossMessageForContact;
	}

	public WebElement getSelectCampaignChildWindow() {
		return SelectCampaignChildWindow;
	}
	

//Method for create contact page for mandatory Fields
	public void contactWithMandatoryFields(String OrganizationName,String Title,String ContactName,String Mobile) {
		OrganizationTextField.sendKeys(OrganizationName);
		TitleTextField.sendKeys(Title);
		ContactNameTextField.sendKeys(ContactName);
		MobileTextField.sendKeys(Mobile);
		CampaignPlusIcon.click();
		SelectCampaignChildWindow.click();
		CreateContactButton.click();
	}
	//Method for create contact page for All Field
	public void contactWithAllField(String OrganizationName,String Title,String Department,String OfficePhone,String ContactName,String Mobile,String Email) {
		OrganizationTextField.sendKeys(OrganizationName);
		TitleTextField.sendKeys(Title);
		DepartmentTextField.sendKeys(Department);
		OfficePhoneTextField.sendKeys(OfficePhone);
		ContactNameTextField.sendKeys(ContactName);
		MobileTextField.sendKeys(Mobile);
		EmailTextField.sendKeys(Email);
		CreateContactButton.click();
		SelectCampaignChildWindow.click();
	}

}
