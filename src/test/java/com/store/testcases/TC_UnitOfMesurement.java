package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.store.pageobject.Unit_of_Mesurement;

public class TC_UnitOfMesurement extends BaseClass {

	Unit_of_Mesurement unit;
	  

	@BeforeMethod
	public void setupPage()
	{
		unit = new Unit_of_Mesurement(driver,wait);
	}

	@Test
	public void rmc() {
		

		unit.openUOMPage();
		unit.openNewbtn();
		unit.openFrame("ifrmodal2");
		unit.UOMname("Test for UOM "); 
		unit.UOMCF("680.00000"); 
		unit.UQCAjax("BOU");
		unit.seStatus("A");
		//unit.saveLocation();

	}
	
} 

