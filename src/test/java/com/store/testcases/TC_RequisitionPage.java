
package com.store.testcases;

import org.testng.ITestContext;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.store.pageobject.RequisitionPage;

public class TC_RequisitionPage extends BaseClass {

    RequisitionPage requisition;
    SoftAssert soft;

    @BeforeMethod
    public void setuppage() {

        requisition = new RequisitionPage(driver, wait); 
    }

    @Test(groups = "requisition")
    public void requisitionAllAction(ITestContext context)
    {

        logger.info("***** Requisition Test Started *****");  

        soft = new SoftAssert();

        // 1. Open Requisition Page

        requisition.openRequisitionPage();

        requisition.clickNewbt();

        // 2. Switch to Requisition Frame

        requisition.openFrame("ifrmodal2");

        // 3. Enter Requisition Details

        requisition.requiredBy("Admin");

        //requisition.depatment("100000003");

       // requisition.godown("BODAKDEV");

        requisition.itemName("Test Item");

        requisition.enterQty("qty"); 

        // 4. Get Requisition Quantity

        String reqQty = requisition.getQty();

        soft.assertEquals( 
                reqQty,
                "30",
                "Requisition quantity is incorrect"
        );

        // 5. Save Requisition

        requisition.saveAllActions();

        // 6. Get Generated Requisition Number

        String reqNo = requisition.getRequisitionNumber();

        logger.info("Generated Requisition Number: " + reqNo);

        logger.info("Requisition Quantity: " + reqQty);

        // 7. Validate Requisition Number

        soft.assertNotNull( 
                reqNo,
                "Requisition Number is null"
        );

        soft.assertFalse(
                reqNo.trim().isEmpty(),
                "Requisition Number is empty"   
        );
        
        // 8. Store Data in TestNG Context

        context.setAttribute("RequisitionNo", reqNo); 

        context.setAttribute("RequisitionQty", reqQty);

        // 9. Authorize Requisition

        requisition.authButton(); 

        logger.info("Requisition saved and authorized successfully");

        logger.info("***** Requisition Test Completed *****"); 

        soft.assertAll();
    }
}
