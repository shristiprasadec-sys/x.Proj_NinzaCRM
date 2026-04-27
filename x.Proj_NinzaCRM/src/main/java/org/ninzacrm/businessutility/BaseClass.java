package org.ninzacrm.businessutility;

import java.io.IOException;
import java.time.Duration;

import org.ninzacrm.genericutility.Fileutility;
import org.ninzacrm.genericutility.JavaUtility;
import org.ninzacrm.genericutility.WebDriverutility;
import org.ninzacrm.object.repository.CampaignPage;
import org.ninzacrm.object.repository.ContactPage;
import org.ninzacrm.object.repository.CreateCampaignPage;
import org.ninzacrm.object.repository.CreateContactPage;
import org.ninzacrm.object.repository.DashboardPage;
import org.ninzacrm.object.repository.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;


public class BaseClass {

	public WebDriver driver = null;
	public static WebDriver sdriver = null;

	//create object for genericUtility classes
	public Fileutility futil = new Fileutility();
	public WebDriverutility wutil = new WebDriverutility();
	public JavaUtility jutil = new JavaUtility();

	public DashboardPage dashboardPage;
	public CampaignPage campaignPage;
	public ContactPage contactPage;
	public CreateCampaignPage createCampaignPage;
	public CreateContactPage createContactPage;
	public LoginPage loginPage;

	@BeforeMethod
	public void beforemethod() throws IOException, InterruptedException {
		Reporter.log("@beforemethod-Login to application", true);
		String USERNAME = futil.readDataFormPropertiesFile("username");
		String PASSWORD = futil.readDataFormPropertiesFile("password");

		//hard wait
		Thread.sleep(4000);

		//Login
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login(USERNAME, PASSWORD);
	}
	@AfterMethod
	public void aftermethod() throws InterruptedException {
		Reporter.log("@aftermethod-logout from appliction", true);

		DashboardPage dashboardPage = new DashboardPage(driver);
		dashboardPage.getToastMessageCloseIcon().click();

		Thread.sleep(500);

		wutil.toMoveToElement(driver, dashboardPage.getProfileButton());
		dashboardPage.getLogOutLink().click();
	}
	@BeforeClass
	public void beforeclass() throws IOException, InterruptedException {
		Reporter.log("@beforeclass - launch browser,maximize,implicit wait,navigate to url", true);
		//read data from external resource file
		String URL = futil.readDataFormPropertiesFile("url");
		String BROWSER  = futil.readDataFormPropertiesFile("browser");
		
		if(BROWSER.equals("chrome")) {
		   driver = new ChromeDriver();
		}
		   else if(BROWSER.equals("edge")) {
		     driver = new EdgeDriver();
		   }
		     else if(BROWSER.equals("firefox")) {
				driver = new FirefoxDriver();
			}
		     else {
		    	 Reporter.log("enter valid browser", true);
		     }
		//create object for edgeDriver class
		//driver = new EdgeDriver();

		//sign driver to sdriver
		sdriver = driver;

		//maximize browser
		wutil.toMaximize(driver);

		//hard wait
		Thread.sleep(1000);

		//implicit wait
		wutil.toImplicitlyWait(driver, 10);

		//hard wait
		Thread.sleep(1000);

		//Navigate to URL
		driver.get(URL);
	}
	
	@AfterClass
	public void afterclass() {
		Reporter.log("@afterclass- close browser", true);
		//close
		driver.quit();
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("@beforetest - starting reports", true);
		Reporter.log("Start reports", true);
		
	}
	@AfterTest
	public void aftertest() {
		Reporter.log("@aftertest - backup the report", true);
		Reporter.log("Backup the report", true);
	}

	@BeforeSuite
	public void beforesuite() {
		Reporter.log("@beforesuite - establishing Database Connection", true);
		Reporter.log("Backup the report", true);
	}

	@AfterSuite
	public void aftersuite() {
		Reporter.log("@aftermethod - logout from application", true);
		Reporter.log("Terminate Database Connection", true);
	}

}




