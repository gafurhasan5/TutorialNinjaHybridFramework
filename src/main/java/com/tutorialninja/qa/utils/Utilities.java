package com.tutorialninja.qa.utils;

import java.util.Date;

public class Utilities {
	public static final int IMPLICIT_WAIT_TIME=10;
	public static final int PAGE_WAIT_LOAD_TIME=15;
	public static String generateTimeStampEmail()
	{
		Date date=new Date();
		String timeStamp= date.toString().replace(" ","_").replace(":","_");
		return "Salman"+timeStamp+"@gmail.com";
	}
	


}
