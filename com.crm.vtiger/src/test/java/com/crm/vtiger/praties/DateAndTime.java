package com.crm.vtiger.praties;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.testng.annotations.Test;

public class DateAndTime {
	@Test
	public void getdata() {
		Calendar cal = Calendar.getInstance();
		Date data = cal.getTime();
		//System.out.println(data);
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy hh-mm-ss");
		String value = sdf.format(data);
		System.out.println(value);
	}

}
