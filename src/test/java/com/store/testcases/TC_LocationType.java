package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import com.store.pageobject.LocationTypePge;

public class TC_LocationType extends BaseClass {

	LocationTypePge location;

	@BeforeMethod
	public void setupPage() 
	{
		location = new LocationTypePge(driver,wait);
	}

	
	@Test(priority = 1)
	public void LocationAllAction() {

		System.out.println("Location test started");

		// Open Location Master in new tab
		location.openLocationTypePage();

		location.clickNewBtn();
		//location.ClickExportBtn();
		location.openFrame("ifrmodal2");
		location.EnterLocationtype("Ahmedabad");
		location.ClickBin();
		location.seStatus("D");

	
	}
}
