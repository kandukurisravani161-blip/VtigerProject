package com.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.ITestListener;

import com.crm.vtiger.GenaricLibary.SeleniumUtility;

public class OrganizationPage implements ITestListener {

		
@FindBy(xpath = "//i")
private WebElement icon;
@FindBy(name = "")private WebElement industry;
@FindBy(name = "")private WebElement assigntype;
@FindBy(name = "")private WebElement typeaddress1;
@FindBy(name = "")private WebElement employes;
@FindBy(name = "")private WebElement billstreet;
@FindBy(name = "")private WebElement save;
@FindBy(name = "")private WebElement cancle;

//initlization
public OrganizationPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getIcon() {
	return icon;
}

public WebElement getIndustry() {
	return industry;
}

public WebElement getAssigntype() {
	return assigntype;
}

public WebElement getTypeaddress1() {
	return typeaddress1;
}

public WebElement getEmployes() {
	return employes;
}

public WebElement getBillstreet() {
	return billstreet;
}

public WebElement getSave() {
	return save;
}

public WebElement getCancle() {
	return cancle;
}
//business logic
public void runOrganization(WebDriver driver,String name,String value) {
	OrganizationPage o = new OrganizationPage(driver);
	o.getIcon().click();
	o.getIndustry().sendKeys(name);
	WebElement address=o.getIndustry();
	SeleniumUtility s=new SeleniumUtility();
	s.selectOptionByValue(address, value);
	
}

}
