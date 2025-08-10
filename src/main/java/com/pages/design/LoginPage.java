package com.pages.design;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.app.baseclass.BaseSpecificMethods;


public class LoginPage extends BaseSpecificMethods {
	
	
public LoginPage enterUsername(String username) {
	clearAndType(locateElement("XPATH","//input[@placeholder='Username']"),username);
	return this;
}


public LoginPage enterPassword(String password) {
	clearAndType(locateElement("XPATH","//input[@placeholder='Password']"),password);
	return this;
}

public DashboardPage clickbtn() {
	clickWithNoSnap(locateElement("XPATH","//button[@type='submit']"));
	//driver.findElement(By.xpath("//button[@type='submit']")).click();
	return new DashboardPage();
}	

	  
}
