package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

//import com.store.pageobject.EmployeeMaster;
import com.store.pageobject.EmployeeMaster_New;


public class TC_EmployeeMaster extends BaseClass {
	
	EmployeeMaster_New emp;
		SoftAssert soft;
		  
		
		@BeforeMethod
		public void setupPage()  
		{
			emp = new EmployeeMaster_New(driver,wait);   
		}
	
		@Test   
		public void EmployeeMasterAllActions() 
		{  
			soft = new SoftAssert(); 
//			try
//			{
			logger.info("**********Employee Master page***************");  
			
			emp.openEmployeeeMasterPage();           
			
			soft.assertEquals(emp.getTitle(), "Employee Master", "Page title is not Matched");
			
			logger.info("**************New Button is visible**************"); 
			soft.assertTrue(emp.newbtn(), "New btn is display...."); 
			System.out.println("PASS: New button is displayed"); 
			emp.openNewbtn();    
			
			logger.info("**************Frame Opened sucssesfully**************"); 
			emp.openFrame("ifrmodal2"); 
			
			
			emp.EnterCardNumber("123");
			soft.assertEquals(emp.getCardNo(), "123", "Card Number is not Matched"); 
			
			emp.branchDropdown("1"); 
			
			//emp.departmentAjax("Test Department");
			
			emp.designationAjax("3"); 
			 
			emp.enterEmpName("Riya");
			emp.enterMiddlename("D");
			emp.enterLastname("Sharma");
			emp.genderDropdown("F");
			emp.enterMobileNo("7857858");  
			
			String email = "emp123"+"@gmail.com";
			emp.personEmail(email);
		    System.out.println("Generated Email: " + email); 
		
			
			emp.selectDate(); 
			emp.enterAddress("Ahmedabad");
			emp.enterPinCode("380060");
			emp.cityAjax("AHMEDABAD");
			emp.city1Ajax("GANDHINAGAR"); 
			emp.nomineeDropdown("Spouse"); 
			emp.statusDropdown("D"); 

			soft.assertAll();    
			
			logger.info("**************Record saved successfully**************");
//			}
//			catch (Exception e)
//	        {
//	            logger.error("Employee Master Test Failed", e); 
//
//	            throw e;
//	        } 
		}                   
	 
}
