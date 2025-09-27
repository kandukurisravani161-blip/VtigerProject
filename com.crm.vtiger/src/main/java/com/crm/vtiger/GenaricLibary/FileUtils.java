package com.crm.vtiger.GenaricLibary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtils {
	public class FileUtilze {
		
		public String readDataFromProperty(String key) throws IOException
		{
			FileInputStream f=new FileInputStream(IpathConstants.propartypath);
			Properties p=new Properties();
			p.load(f);
			String data=p.getProperty(key);
			return data;
		}

 public void readDataFromExcel(String sheet,int row,int cell) {
	FileInputStream fis=new FileInputStream(IpathConstants.excelpath);
		
		workbook w=workbookfactory.create(fis);
	w.getsheet(sheet).getrow(row)
}

	


}

	public String readDataFromproperty(String string, int i, int j) {
		// TODO Auto-generated method stub
		return null;
	}

}