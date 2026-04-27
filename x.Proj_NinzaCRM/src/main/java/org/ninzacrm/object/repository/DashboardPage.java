package org.ninzacrm.object.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class DashboardPage {

	//declaration

	 
	@FindBy (xpath = "//a[normalize-space()='Dashboard']")
	private WebElement DashboardLink;

	@FindBy (xpath = "//a[text()='Campaigns']")
	private WebElement CampaignsLink;

	@FindBy (xpath = "//a[text()='Contacts']")
	private WebElement ContactsLink;

	@FindBy (xpath = "//a[text()='Leads']")
	private WebElement LeadsLink;

	@FindBy (xpath = "//a[text()='Opportunities']")
	private WebElement OpportunitiesLink;

	@FindBy (xpath = "//a[text()='Products']")
	private WebElement ProductsLink;

	@FindBy (xpath = "//a[text()='Quotes']")
	private WebElement QuotesLink;

	@FindBy (xpath = "//a[text()='Purchase Order']")
	private WebElement PurchaseOrderLink;

	@FindBy (xpath = "//a[text()='Sales Order']")
	private WebElement SalesOrderLink;

	@FindBy (xpath = "//a[text()='Invoice]")
	private WebElement InvoiceLink;

	@FindBy (xpath = "//div[@class='user-icon']")
	private WebElement ProfileButton;

	@FindBy (xpath = "//div[@class='dropdown-item logout']")
	private WebElement LogOutLink;
	
	@FindBy (xpath = "//button[contains(text(),'✖︎')]")
	private WebElement ToastMessageCloseIcon;


	//initialization
	public DashboardPage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//getters

	
	public WebElement getDashboardLink() {
		return DashboardLink;
	}
	public WebElement getCampaignsLink() {
		return CampaignsLink;
	}
	public WebElement getContactsLink() {
		return ContactsLink;
	}
	public WebElement getLeadsLink() {
		return LeadsLink;
	}
	public WebElement getOpportunitiesLink() {
		return OpportunitiesLink;
	}
	public WebElement getProductsLink() {
		return ProductsLink;
	}
	public WebElement getQuotesLink() {
		return QuotesLink;
	}
	public WebElement getPurchaseOrderLink() {
		return PurchaseOrderLink;
	}
	public WebElement getSalesOrderLink() {
		return SalesOrderLink;
	}
	public WebElement getInvoiceLink() {
		return InvoiceLink;
	}
	public WebElement getProfileButton() {
		return ProfileButton;
	}
	public WebElement getLogOutLink() {
		return LogOutLink;
	}
	public WebElement getToastMessageCloseIcon() {
		return ToastMessageCloseIcon;
	}

	
	public void logout() {
        ToastMessageCloseIcon.click();
		ProfileButton.click();
		LogOutLink.click();

	
	}

}