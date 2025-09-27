package com.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vtiger.GenaricLibary.SeleniumUtility;

public class HomePage {
	//decleration
	@FindBy(xpath ="//img[@src='themes/softed/images/user.PNG']")
	private WebElement imgaddress;
	@FindBy(linkText ="Sign Out" )
	private WebElement signout;
	
	
	@FindBy(linkText = "")private WebElement organizations;
	@FindBy(linkText = "")private WebElement contacts;
	@FindBy(linkText = "")private WebElement opportunities;
	
	
	//initlazation
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//utilization
	public WebElement getImgaddress() {
		return imgaddress;
	}
	public WebElement getSignout() {
		return signout;
	}
	
	public WebElement getOrganizations() {
		return organizations;
	}
	public WebElement getContacts() {
		return contacts;
	}
	public WebElement getOpportunities() {
		return opportunities;
	}
	//bussiness logic
	public void logout(WebDriver driver) {
		HomePage hp=new HomePage(driver);
		WebElement element=hp.getImgaddress();
		SeleniumUtility s=new SeleniumUtility();
		s.mouseHover(driver, element);
		hp.getSignout().click();
		
	}
	public void clickOrganization(WebDriver driver) {
		HomePage hp=new HomePage(driver);
		hp.getOrganizations();
	}

}
