package org.ninzacrm.genericutility;

import java.time.LocalDateTime;
import java.util.UUID;

public class JavaUtility {
	 public String timeStamp() {
		 String time = LocalDateTime.now().toString().replace(":", "_");
		 return time;
		 
	 }
	 public String toGenerateRandomData() {
		    String randomdata = UUID.randomUUID()
		                            .toString()
		                            .replaceAll("[^a-zA-Z]", "");
		    return randomdata;
		}
	 public String toGenerateRandom10DigitNumber() {
		return String.valueOf(System.currentTimeMillis()).substring(0, 9);
	 }
	
}