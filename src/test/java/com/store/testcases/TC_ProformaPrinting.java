
package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


import com.store.pageobject.ProformaPrinting;

public class TC_ProformaPrinting extends BaseClass { 

	ProformaPrinting proforma;
    SoftAssert soft;

    @BeforeMethod
    public void setupMethod() {

        proforma = new ProformaPrinting(driver, wait);
    }

    @Test
    public void profomaPrintingAllActions() {

        soft = new SoftAssert(); 

        // 1. Open proforma Invoice

        proforma.openProformaPAge();

        proforma.newButton();

        proforma.openFrame("ifrmodal2");


        // 2. Enter Invoice Details

        proforma.selectDate();

        proforma.selectTaxType("1");

        //proforma.selectQuotationNo("QT/00/2526/00001");

        proforma.selectPartyName("ADIDAS");
        
        proforma.selectPaymentTerm("15 Days");

        proforma.enterRefNo("45678"); 

        proforma.enterRefDate();

        proforma.selectItem("DevERP BAGS KGS");

        proforma.enterQty("20");

        proforma.enterListRate("150"); 

        proforma.selectBusinessTer("Delivery");

        proforma.enterRemarks("Remarks field");  
        
     // 6. Save Invoice

        proforma.saveInvoice();

        logger.info("Proforma Invoice Save button clicked");
        
//        String proformaNo = proforma.getProformaNo();
//
//        System.out.println("Proforma Invoice Number: " + proformaNo);
        
        proforma.waitForProformaInvoiceNo();
        
     



        // 3. Fetch Actual Values

        String actualProformaNo = proforma.getProformaNo();

        String actualDate = proforma.getDate();

        String actualTaxType = proforma.getTaxType();

        //String actualQuotation = proforma.getQuotationNo();

        String actualParty = proforma.getPartyName();

        String actualPONo = proforma.getPONo();

        String actualPODate = proforma.getPODate();

        String actualItem = proforma.getItemName();

        String actualQty = proforma.getQty();

        String actualRate = proforma.getListRate();

        String actualTerm = proforma.getBusinessTerm();

        String actualRemarks = proforma.getRemarks(); 


        // 4. Print Actual Values

        logger.info("Proforma Number: " + actualProformaNo); 

        logger.info("Date: " + actualDate);

        logger.info("Tax Type: " + actualTaxType);

       //logger.info("Quotation: " + actualQuotation);

        logger.info("Party: " + actualParty);

        logger.info("PO Number: " + actualPONo);

        logger.info("PO Date: " + actualPODate); 

        logger.info("Item: " + actualItem);

        logger.info("Quantity: " + actualQty);

        logger.info("List Rate: " + actualRate);

        logger.info("Business Term: " + actualTerm);

        logger.info("Remarks: " + actualRemarks);


        // 5. Soft Assertions

        soft.assertFalse(
                actualProformaNo.isEmpty(),
                "FAIL: Proforma Number not generated"
        );

        soft.assertFalse(
                actualDate.isEmpty(),
                "FAIL: Date is empty"
        );

        soft.assertEquals(
                actualTaxType,
                "1",
                "FAIL: Tax Type is incorrect"
        );

//        soft.assertEquals( 
//                actualQuotation,
//                "QT/00/2526/00001",
//                "FAIL: Quotation Number is incorrect"
//        );

//        soft.assertTrue(
//                actualParty.toUpperCase().contains("AARYA ENTERPRISE"),
//                "FAIL: Party Name is incorrect"
//        );

        soft.assertEquals(
                actualPONo,
                "45678",
                "FAIL: PO Number is incorrect"
        );

        soft.assertEquals(
                actualPODate,
                "10/12/2026",
                "FAIL: PO Date is incorrect" 
        );

//        soft.assertTrue(
//                actualItem.toUpperCase().contains("20MM"),
//                "FAIL: Item Name is incorrect"
//        );

        soft.assertEquals(
                actualQty,
                "20",
                "FAIL: Quantity is incorrect"
        );

        soft.assertEquals(
                actualRate,
                "150",
                "FAIL: List Rate is incorrect" 
        );

//        soft.assertTrue(
//                actualTerm.toUpperCase().contains("DELIVERY"),
//                "FAIL: Business Term is incorrect"
//        );

        soft.assertEquals(
        		actualRemarks,
                "Remarks field", 
                "FAIL: Remarks are incorrect" 
        );
        
       
        // 7. Final Assertion
        soft.assertAll();  
       

    }

}









