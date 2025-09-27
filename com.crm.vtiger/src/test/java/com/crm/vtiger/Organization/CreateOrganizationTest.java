package com.crm.vtiger.Organization;

import java.io.IOException;

@Listeners(ListenerImplementation.class)

import org.testng.annotations.Test;

import com.crm.vtiger.GenaricLibary.BaseClass;
import com.crm.vtiger.GenaricLibary.FileUtils;
import com.crm.vtiger.GenaricLibary.JavaUtilty;
import com.crm.vtiger.ObjectRepository.HomePage;
import com.crm.vtiger.ObjectRepository.OrganizationPage;

public class CreateOrganizationTest extends BaseClass{
	@Test
	public void createOrg()throws EncryptedDocumentException,IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOrganization(driver);
		OrganizationPage op=new OrganizationPage(driver);
		FileUtils f=new FileUtils();
		JavaUtilty jutil=
		String name=f.readDataFromproperty("Orgdata",1,1);
		//op.createorg(driver,name,"Engineerig");
		op.runOrganization(driver, name+" "+ran, "engineering");
		
		
				
	}

}
