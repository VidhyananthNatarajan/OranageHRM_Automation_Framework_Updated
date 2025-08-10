package com.testcases;

import java.io.IOException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.app.baseclass.BaseSpecificMethods;
import com.datautilities.reporting.DataLibrary;
import com.pages.design.DashboardPage;
import com.pages.design.LoginPage;

public class TC01_Login_Functionality extends BaseSpecificMethods {
	
	@BeforeTest
	public void testinputs() {
	
	testCaseName ="Login functionality";
	testCaseDescription ="To Validate whether user is able to login";
    author ="Automation Tester";
	category="smoketest";
		
	}

	@Test (dataProvider ="fetchData")	
	public void loginHRM(String username, String password ) {
		
	LoginPage lp = new LoginPage();
	lp.enterUsername(username);
	lp.enterPassword(password);
	lp.clickbtn();

	DashboardPage dp = new DashboardPage();
	dp.clickadminlink();
		
	} 
	
	@DataProvider(name ="fetchData")
	public Object[][] fetchData() throws IOException {
		//return .readExcelData(dataSheetName);
		return DataLibrary.readExcelData();
	}	


}
