package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.store.pageobject.Inquiry_Page;

public class TC_InquiryPage extends BaseClass
{

	Inquiry_Page inquiry;
	SoftAssert soft;
	
	@BeforeMethod
    public void setuppage() {

		inquiry = new Inquiry_Page(driver, wait);
    }

    @Test//(priority=0)
    public void inquiryAllAction()
    {
    	soft=new SoftAssert();
    	inquiry.openInquiryPage();
    	inquiry.clickNewbt();
    	inquiry.openFrame("ifrmodal2"); 
    	inquiry.selectExpiryDate(); 
    	inquiry.itemNameAjax("RMC - M15"); 
    	inquiry.enterQty("10.45");
    	inquiry.vendorNameAjax("Aditya Crane Service");     
    	inquiry.submitBY("By Phone");
    	inquiry.enterRemarks("Remarks field");  
    	inquiry.save();  
    	//inquiry.authBtn();
    	 
    	//logger.info("Inquiry page saved Successfully...");
    	
    	inquiry.waitForInquiryNo(); 
    	inquiry.waitForHSNCode();
    	
//    	//===========Fetch Actual values:===========
    	String actualInquiryNo=inquiry.getinquiryNo();
    	String actualExpiryDate=inquiry.getExpiryDate();
    	String actualItemName=inquiry.getItemName();
    	String actualHSNCode=inquiry.HSNCode();
    	String actualQty=inquiry.getQty();
    	String actualVendorName=inquiry.getVendorName();
    	String actualSubmitBy=inquiry.getSubmitBy();
    	String actualRemark=inquiry.getRemarks();
//    	
//    	//============Print the actual value==============
    	logger.info("Inquiry No"+actualInquiryNo); 
    	logger.info("Expiry Date"+actualExpiryDate);
    	logger.info("Item Name="+actualItemName);
    	logger.info("HSN Code"+actualHSNCode);
    	logger.info("Quantity="+actualQty);
    	logger.info("Vendor Name="+actualVendorName);   
    	logger.info("Submit by="+actualSubmitBy);
    	logger.info("Remarks fiedl"+actualRemark);
    	
    	
    	
        // ===========Verify All Fields=============

    	soft.assertTrue(!inquiry.getinquiryNo().isEmpty(),  
                "Inquiry Number is not generated");

    	soft.assertEquals(inquiry.getExpiryDate(), "17/12/2026",
                "Expiry Date is incorrect");

    	soft.assertEquals(inquiry.getItemName(), "CLUTCH PLATE", 
                "Item Name is incorrect");
    	
    	soft.assertTrue(!inquiry.HSNCode().isEmpty(), 
                "HSN Code is not generated");

    	soft.assertEquals(inquiry.getQty(), "30",
                "Quantity is incorrect");

    	soft.assertEquals(inquiry.getVendorName(), "ABC Vendor",
                "Vendor Name is incorrect");

    	soft.assertEquals(inquiry.getSubmitBy(), "ADMIN",
                "Submit By is incorrect");

    	soft.assertEquals(inquiry.getRemarks(), "Test Inquiry",
                "Remarks are incorrect");

        // Final Assertion 
    	soft.assertAll();    

	 
    }
    
}
