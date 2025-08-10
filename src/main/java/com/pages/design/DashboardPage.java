package com.pages.design;

import org.openqa.selenium.By;

import com.app.baseclass.BaseSpecificMethods;
import com.mode.api.reusablecomponents.SeleniumBaseComponents;

public class DashboardPage extends SeleniumBaseComponents {
	
	public AdminPage clickadminlink() {
		locateElement("LINK_TEXT","Admin").click();
		return new AdminPage();
		
	}

}
