package org.ninzacrm.campaign.module;

import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;
import org.ninzacrm.object.repository.CampaignPage;
import org.ninzacrm.object.repository.CreateCampaignPage;
import org.ninzacrm.object.repository.DashboardPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;

public class TC002_VerifyUserIsAbleToCreateCampaignWithAllFieldsImpementingConfigurationAnnotationTest extends BaseClass {
	public void test() throws InterruptedException, IOException {
		Reporter.log("@test - Testcase and Validation",true);

		//read data from java utility file
		String RANDOMDATA = jutil.toGenerateRandomData();
		
		//entering the data in campaign page component
		String CAMPAIGNNAME = futil.readDataFormExcelFile("Sheeet1", 3, 0)+RANDOMDATA;
		String CAMPAIGNSTATUS = futil.readDataFormExcelFile("Sheet1", 3, 1);
		String TARGETSIZE = futil.readDataFormExcelFile("Sheet1", 5, 2);
		String EXPECTEDCLOSEDATE = futil.readDataFormExcelFile("Sheet1", 5, 3);
		String TARGETAUDIANCE = futil.readDataFormExcelFile("Sheer1", 5, 4);
		String DESCRIPTION = futil.readDataFormExcelFile("Sheet1", 5, 5);
		
		//VerifyUserIsAbleToCreateCampaignWithAllFields-Test Script````````````
		DashboardPage dashboardPage = new DashboardPage(driver);
		dashboardPage.getCampaignsLink().click();
		
		//To click campaign page
		CampaignPage campaignPage = new CampaignPage(driver);
		campaignPage.getCreateCampaigns().click();
		
		//To create campaign page
		CreateCampaignPage creatececampaignpage = new CreateCampaignPage(driver);
		creatececampaignpage.withAllFields(CAMPAIGNNAME, CAMPAIGNSTATUS, TARGETSIZE, EXPECTEDCLOSEDATE, TARGETAUDIANCE, DESCRIPTION);
		
		creatececampaignpage.getCampaignNameTextField().sendKeys(CAMPAIGNNAME);
		creatececampaignpage.getTargetSizeTextField().sendKeys(TARGETSIZE);
	    creatececampaignpage.getCreatePageButton().click();
		
		String EXPECTEDRESULT = "Campaign "+CAMPAIGNNAME+" Successfully Added";
		
		Thread.sleep(500);
		
		WebElement CloseIcon = creatececampaignpage.getToastMessageCloseIcon();
		wutil.toMoveToElement(driver, CloseIcon);
		
		WebElement TOASTMESSAGE = creatececampaignpage.getToastMessage();
		String ACTUALRESULT = TOASTMESSAGE.getText();
		
		Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
	}
}
