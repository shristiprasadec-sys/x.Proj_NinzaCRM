package org.ninzacrm.genericutility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerUtility implements IRetryAnalyzer {

	int upperlimit = 3;
			int num = 0;
			
			@Override
			public boolean retry(ITestResult result) {
				
			 if(num<upperlimit) {
				 num++;
				return true;
			}
			return false;
			
			

	}

}
