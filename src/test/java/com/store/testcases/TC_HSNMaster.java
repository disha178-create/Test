package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.store.pageobject.HsnMasterPage;


public class TC_HSNMaster extends BaseClass {
	
	HsnMasterPage hsn;
	SoftAssert soft;
	
	@BeforeMethod
    public void setupPage() {
  
    	hsn=new HsnMasterPage(driver,wait); 
    	soft= new SoftAssert(); 
    }

	@Test
	public void HSNAllActions()
	{
		hsn.openHsnPage(); 
		soft.assertEquals(hsn.getTitle(), "HSN", "Page title mismatch"); 
		      
		hsn.openNewbtn();
		soft.assertTrue(hsn.displaynewbtn(), "Button is not display"); 
		hsn.openFrame("ifrmodal2"); 
		hsn.EnterHSNCode("1234");
	
		
		hsn.SelectTaxType("0.25");
		hsn.EnterHSNName("RMC-M20");
		hsn.EnterDescription("This id Description field"); 
		hsn.SelectStatus("D"); 
		hsn.screenshots(); 
		hsn.assertall();         
		
		
	}
	
}
