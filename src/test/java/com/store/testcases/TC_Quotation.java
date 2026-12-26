package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.store.pageobject.PurchaseQuotation;

public class TC_Quotation extends BaseClass
{
	PurchaseQuotation quotation;
    SoftAssert soft;

    @BeforeMethod
    public void setuppage()
    {
    	quotation = new PurchaseQuotation(driver, wait); 
    }

    
    @Test(priority=1)
    public void quotationAllAction()
    {
    	soft=new SoftAssert(); 
    	
        //logger.info("***** Quotation Test Started *****");    
        quotation.openQuotationPage();
        quotation.clickNewbt();
        quotation.openFrame("ifrmodal2");
        quotation.taxTypeDropdown("3");
        quotation.vendorNameAjax("Aditya Crane Service");
        quotation.enterRefNo("QT/123/567"); 
        quotation.selectRefDate();
        quotation.selectPaymentTerm("15 Days");
        quotation.selectItemName("ADMIXER (KG)");
        quotation.itemtaxType("18");
        quotation.enterQty("40.56");
        quotation.enterListRate("850.60"); 
        quotation.selectBusinessTer("Quotation Annexure"); 
        //quotation.checkAjaxValues();
        quotation.saveQuotation();
        //========Wait for quotation number is visible=========
        quotation.waitForQuotationNo();   
        
        quotation.openQuotationApprPage(); 
        quotation.approveItem();
        quotation.authorizeRecord(); 
        quotation.refresh();
        //quotation.backToPurchaseQuotation();  
//       // quotation.exitCurrentFrame();
//        quotation.backToQuotationFrame();   

        System.out.println(quotation.vendorTextbox()+"Vendor NAme");
        
        String actualquono=quotation.getQuotationNo();
        String actualtaxtype=quotation.getTaxType();
        String actualvendor=quotation.getVendorName();
        String actualRefNo=quotation.getReferenceNo();
        String actualRefDate=quotation.getReferenceDate(); 
        String actualPayTerm=quotation.getPaymentTerm();
        String actualitem=quotation.getItemName();
        String actualitemtax=quotation.getItemTax();
        String actualQty=quotation.getQty();
        String actualRate=quotation.getRate(); 
        String actualBusiness=quotation.getBusinessTerm();     
        
        
        
        
       //==========Print the Actual values============
        
        logger.info("Quotation Number="+actualquono);
        logger.info("Tax Type="+actualtaxtype);
        logger.info("Vendor Name"+actualvendor);
        logger.info("Reference No"+actualRefNo);
        logger.info("Reference Date"+actualRefDate);
        logger.info("Payment Term"+actualPayTerm);
        logger.info("Item Name"+actualitem);
        logger.info("Item Tax "+actualitemtax);
        logger.info("Item Quantity"+actualQty);
        logger.info("List Rate"+actualRate);
        logger.info("Business Term"+actualBusiness);  
        
        
        //=============Assertion============
        try
        {
        soft.assertTrue(true, actualquono);
        soft.assertEquals(actualtaxtype, "3", "Fail:Tax type is not matched");
        soft.assertEquals(actualvendor, "DEVERP Solution", "Fail:Vendor Name is not matched");
        soft.assertEquals(actualRefNo, "QT/123/567", "Fail:Reference No is not matched");
        soft.assertEquals(actualRefDate, "01-Jan-2027", "Fail:Reference date should not be future");
        soft.assertEquals(actualPayTerm, "10 Days", "Fail:Select valid payment term");
        soft.assertEquals(actualitem, "ADMIXER (KG)", "Fail:Item is not matched");
        soft.assertEquals(actualitemtax, "18", "Fail:Tax type is not matched");
        soft.assertEquals(actualQty, "ABS", "Fail:Select valid quantity");
        } 
        catch (Exception e)
        {
            logger.error("Assertion validation error: " + e.getMessage());  
            throw e;
        } 
        finally 
        {
            soft.assertAll(); 
        }
        
        	
       
        
        
    }  
    
}
