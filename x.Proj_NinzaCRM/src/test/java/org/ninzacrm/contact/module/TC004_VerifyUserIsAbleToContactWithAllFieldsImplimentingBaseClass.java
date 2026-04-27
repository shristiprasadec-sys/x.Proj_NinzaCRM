package org.ninzacrm.contact.module;

import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;

import org.ninzacrm.genericutility.WebDriverutility;
import org.ninzacrm.object.repository.ContactPage;
import org.ninzacrm.object.repository.CreateContactPage;
import org.ninzacrm.object.repository.DashboardPage;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class TC004_VerifyUserIsAbleToContactWithAllFieldsImplimentingBaseClass extends BaseClass {

	@Test
	public void test() throws IOException, InterruptedException {
		
		Reporter.log("@test-Test Case and Validation",true);
		
		 WebDriverutility wutil=new WebDriverutility();
		
		//read data from java utility file
		String RANDOMDATA = jutil.toGenerateRandomData();
		String RANDOMNUMBER = jutil.toGenerateRandom10DigitNumber();
		
		//entering the data in contact page component
		String ORGANIZATIONNAME = futil.readDataFormExcelFile("Sheet1",8,0)+RANDOMDATA;
		String TITLE = futil.readDataFormExcelFile("Sheet1",8,1);
		String DEPARTMENT = futil.readDataFormExcelFile("Sheet1",8,2);
		String OFFICEPHONE = futil.readDataFormExcelFile("Sheet1",8,3);
		String CONTACTNAME = futil.readDataFormExcelFile("Sheet1",8,4);
		String MOBILE = futil.readDataFormExcelFile("Sheet1",8,5)+RANDOMNUMBER;
		String EMAIL = futil.readDataFormExcelFile("Sheet1",8,6)+RANDOMDATA+"@gmail.com";
		
		//VerifyUserIsAbleToCreateContactWithAllFields-Test Script
		DashboardPage dashboardpage= new DashboardPage(driver);
		dashboardpage.getContactsLink().click();
		
		//to click  contact button
		ContactPage contactPage = new ContactPage(driver);
		contactPage.getTargetCreateContactButton().click();
		
		//to create contact page
		CreateContactPage createContactPage = new CreateContactPage(driver);
		createContactPage.contactWithAllField(ORGANIZATIONNAME, TITLE, DEPARTMENT, OFFICEPHONE, CONTACTNAME, MOBILE, EMAIL);
		Thread.sleep(1000);
		createContactPage.getCampaignPlusIcon().click();
		//switch window
		Thread.sleep(1000);
		 wutil.toSwitchTo(driver, "Select Campaign");
		 Thread.sleep(1000);	
		createContactPage.getSelectCampaignChildWindow().click();
			
		wutil.toSwitchTo(driver, "Ninza CRM");
		
		createContactPage.getCreateContactButton().click();
		
		String EXPECTEDRESULT = "Contact "+CONTACTNAME+" Successfully Added";
		System.out.println(EXPECTEDRESULT);
		
		Thread.sleep(1000);
		WebElement closeIcon = createContactPage.getTossMessageCloseIconForContact();
		wutil.toMoveToElement(driver, closeIcon);
		
		WebElement TOASTMESSAGE = createContactPage.getTossMessageForContact();
		String ACTUALRESULT = TOASTMESSAGE.getText();
		System.out.println(ACTUALRESULT);
		
		Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
		
		//driver.quit();
         
		
		
		
		
		
		
		
		
		
		
		
}
}