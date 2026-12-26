package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.store.pageobject.LocationPage;

public class TC_LocationPage extends BaseClass {

	LocationPage location;

	@BeforeMethod
	public void setupPage() 
	{
		location = new LocationPage(driver,wait);
	}

	
	@Test(priority = 1)
	public void LocationAllAction() {

		System.out.println("Location test started"); 

		// Open Location Master in new tab
		location.openLocationPage(); 

		location.clickNewBtn();
		location.openFrame("ifrmodal2");
		location.GodownAjax("2");
		location.LocationName("Test");
		location.ClickOnIcon("SHREEYA CORPORATION");
		//location.SelectFromDp();
		location.ClickBin();
		location.ClickRej();
		location.EnterDesc("This is Description field.");
		location.seStatus("D");
		//location.clickLocation();
	
	}
}
