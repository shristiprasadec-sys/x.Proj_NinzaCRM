package org.ninzacrm.object.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {


	//declaration

	@FindBy (xpath = "//select[@class='form-control']")
	private WebElement CampaignsSearch;

	@FindBy (xpath = "//input[@class='form-control']")
	private WebElement CampaignsId;

	@FindBy (xpath = "//button[.//span='Create Campaign']")
	private WebElement CreateCampaigns;
  
	//initialization
		public CampaignPage (WebDriver driver) {
			PageFactory.initElements(driver, this);
    }
	
	//getter
   
	public WebElement getCampaignsSearch() {
		return CampaignsSearch;
	}
	public WebElement getCampaignsId() {
		return CampaignsId;
	}
	public WebElement getCreateCampaigns() {
		return CreateCampaigns;
	}
	}
       
    