package com.crm.vtiger.GenaricLibary;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.crm.vtiger.ObjectRepository.HomePage;
import com.crm.vtiger.ObjectRepository.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	FileUtils f=new FileUtils();
	SeleniumUtility sutil=new SeleniumUtility();

	@BeforeSuite
	public void databaseConnected() {
				Reporter.log("database connected successfuly",true);
	}
	@BeforeTest
	public void launchBrowser() throws IOException {
		driver=new ChromeDriver();
		//SeleniumUtility sutil=new SeleniumUtility();
		//sutil.maximizeBrowser(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String URL=f.readDataFromProperty("url");
		//driver.get(URL);
		sutil.navigateToUrl(driver, URL);
		Reporter.log("browser launched successfully",true);
	}
	@BeforeMethod
	public void loginToVtiger() throws IOException{
		LoginPage lp=new LoginPage(driver);
		String un=f.readDataFromProperty("username");
		String pw=f.readDataFromProperty("password");
		lp.login(driver, un, pw);
		Reporter.log("logged in sucessfully",true);
	}
	
	
	
		@AfterMethod
		public void logoutFromVtiger() {
			HomePage hp=new HomePage(driver);
			//WebElement element=hp.getImgaddress();
			//Actions a=new Actions(driver);
			//a.moveToElement(element).click();
			hp.logout(driver);
			//hp.getSignout().click();
			Reporter.log("logged out sucessfully",true);
		}
		@AfterTest
		public void BrowserClose() {
			sutil.closeBrowser(driver);
			Reporter.log("browser closed sucessfully",true);
		}
		@AfterSuite
		public void databasedisconnectton() {
			Reporter.log("database disconnected",true);
		}
	}

