package org.ninzacrm.object.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {

	//declaration
	
	@FindBy (xpath = "//button[@type='submit']")
	private WebElement CreateCampaignButton;

	@FindBy (xpath = "//input[@name='campaignId']")
	private WebElement CampaignIDTextField;

	@FindBy (xpath = "//input[@name='campaignName']")
	private WebElement CampaignNameTextField;

	@FindBy (xpath = "//input[@name='campaignStatus']")
	private WebElement CampaignStatusTextField;

	@FindBy (xpath = "//input[@name='targetSize']")
	private WebElement TargetSizeTextField;

	@FindBy (xpath = "//input[@name='expectedCloseDate']")
	private WebElement ExpectedCloseDateTextField;

	@FindBy (xpath = "//input[@name='targetAudience']")
	private WebElement TargetAudienceTextField;

	@FindBy (xpath = "//textarea[@name='description']")
	private WebElement DescriptionTextField;

	@FindBy (xpath = "//button[text()='Create Campaign']")
	private WebElement CreatePageButton;

	@FindBy (xpath = "//button[contains(text(),'✖︎')]")
	private WebElement ToastMessageCloseIcon;

	@FindBy (xpath = "//div[@class='Toastify__toast-body']")
	private WebElement ToastMessage;

	@FindBy (xpath = "//button[@type='submit']")
	private WebElement TargetSubmitButton;


	//initialization
	public CreateCampaignPage (WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	//getter

	public WebElement getCreateCampaignButton() {
		return CreateCampaignButton;
	}

	public WebElement getCampaignIDTextField() {
		return CampaignIDTextField;
	}

	public WebElement getCampaignNameTextField() {
		return CampaignNameTextField;
	}

	public WebElement getCampaignStatusTextField() {
		return CampaignStatusTextField;
	}

	public WebElement getTargetSizeTextField() {
		return TargetSizeTextField;
	}

	public WebElement getExpectedCloseDateTextField() {
		return ExpectedCloseDateTextField;
	}

	public WebElement getTargetAudienceTextField() {
		return TargetAudienceTextField;
	}

	public WebElement getDescriptionTextField() {
		return DescriptionTextField;
	}

	public WebElement getCreatePageButton() {
		return CreatePageButton;
	}

	public WebElement getToastMessageCloseIcon() {
		return ToastMessageCloseIcon;
	}

	public WebElement getToastMessage() {
		return ToastMessage;
	}

	public WebElement getTargetSubmitButton() {
		return TargetSubmitButton;
	}


public void campaignWithMandatoryFields(String CampaignName,String TargetSize) {
	CampaignNameTextField.sendKeys(CampaignName);
	TargetSizeTextField.sendKeys(TargetSize);
	CreatePageButton.click();
}
public void withAllFields(String CampaignName,String CampaignStatus,String TargetSize,
		String ExpectedCloseDate,String TargetAudiance, String Description) {
	CampaignIDTextField.sendKeys(CampaignName);
	CampaignStatusTextField.sendKeys(CampaignStatus);
	TargetSizeTextField.sendKeys(TargetSize);
	ExpectedCloseDateTextField.sendKeys(ExpectedCloseDate);
	TargetAudienceTextField.sendKeys(TargetAudiance);
	DescriptionTextField.sendKeys(Description);
	CreateCampaignButton.click();
	
}
		

}
