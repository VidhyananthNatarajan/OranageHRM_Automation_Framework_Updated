package com.app.baseclass;

import java.io.IOException;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;


import com.datautilities.reporting.DataLibrary;
import com.mode.api.reusablecomponents.SeleniumBaseComponents;

public class BaseSpecificMethods extends SeleniumBaseComponents{
	
	//public String dataSheetName;
				
		@BeforeMethod
		public void beforeMethod() {
			eachNode = test.createNode(testCaseName);
			startApp("chrome","https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		}

		@AfterMethod
		public void afterMethod() {
			closeBrowser();
		}

		
		
		

	}
	
