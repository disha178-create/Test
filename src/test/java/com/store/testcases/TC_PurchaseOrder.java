package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.store.pageobject.PurchaseOrder;

public class TC_PurchaseOrder extends BaseClass
{
	
		PurchaseOrder order;
	    SoftAssert soft;
	
	    @BeforeMethod
	    public void setuppage()
	    {
	    	order = new PurchaseOrder(driver, wait);
	    }
	
	    
	    @Test(priority=2)
	    public void purchaseOrderAllAction()
	    {
	    	soft=new SoftAssert();
	    	order.openPurchaseOrderPage();
	    	order.clickNewbt();
	    	order.openFrame("ifrmodal2");
	    	order.selectValidDate();
	    	order.taxTypeDropdown("Purchase GST"); 
	    	order.selectEstDate();
	    	order.vendorNameAjax("Aditya Crane Service"); 
	    	order.enterRefNo("PO/34/6788");
	    	order.selectRefDate();
	    	order.addItemRow(2);
	    	order.selectItemName("ADMIXER (KG)"); 
	    	order.enterRate("350");
	    	order.enterqty("50.678");
	    	order.selectItemNameTwo("20MM");
	    	order.enterRateTwo("150.67");
	    	order.enterqtyTwo("10");
	    	order.selectItemNameThree("10MM");
	    	order.enterRateThree("1450");
	    	order.enterqtyThree("56");
	    	order.termAdd();
	    	order.selectBusinessTer("Quotation Annexure");  
	    	order.enterRemark("Remarks field");
	    	order.selectHandledBy("ADMIN");
	    	order.savePurchaseOrder();
	    	order.authorizeRecord(); 
	    	order.waitForOrderNo();
	    	
	    	
	    	//==============Get the Actual Values=================
	    	
	    	logger.info(order.getPONo()+"Purchase Number");
	    	logger.info(order.getvalidDate()+"Valid Date");
	    	logger.info(order.getTaxType()+"Tax Type");
	    	logger.info(order.getEstDate()+"Estimate Date");
	    	logger.info(order.getVendorName()+"Vendor Name");
	    	logger.info(order.getRefDate()+"Reference Date");
	    	logger.info(order.getItemName()+"Item Name");
	    	logger.info(order.getListRate()+"List Rate");
	    	logger.info(order.getQty()+"Quantity");
	    	logger.info(order.getTerm()+"Bussiness Term");  
	    	

	    	//=============Apply Assertion================
	    	try
	    	{
	    	soft.assertEquals(order.getvalidDate(), "15-Dec-2026", "Fail:Valid date should not be Future");
	    	soft.assertEquals(order.getTaxType(), "Purchase GST", "Fail:Tax Type is mismatched");
	    	soft.assertEquals(order.getEstDate(), "01-Dec-2026", "Fail:Estimate date is not valid");
	    	soft.assertEquals(order.getVendorName(), "Aditya Crane Service", "Fail:Vendor name is not matched");
	    	soft.assertEquals(order.getRefNo(), "PO/34/6788", "Pass:Reference No is right");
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
