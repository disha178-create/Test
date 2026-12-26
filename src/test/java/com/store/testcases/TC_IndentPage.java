
package com.store.testcases;

import org.testng.ITestContext;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.store.pageobject.RequisitionPage;
import com.store.pageobject.IndentPage;

public class TC_IndentPage extends BaseClass {

    RequisitionPage requisition;
    IndentPage indent;

    SoftAssert soft;


    @BeforeMethod
    public void setuppage() {

        requisition = new RequisitionPage(driver, wait);   

        indent = new IndentPage(driver, wait);
    }


    @Test(dependsOnGroups = "requisition",groups = "indent")
    public void indent(ITestContext context) {

        soft = new SoftAssert(); 


        // 1. Get Requisition Data from Previous Test

        String expectedReqNo =
                (String) context.getAttribute("RequisitionNo");

        String expectedQty =
                (String) context.getAttribute("RequisitionQty"); 



        // 2. Open Action -> Indent

        // Current browser should still be on the saved
        // Requisition form inside ifrmodal2.

        requisition.actionButton();

        requisition.clickIndentbtn();
//
//
//        // 3. Switch to Indent Frame
//
        indent.openIndentFrame();
        
        indent.saveIndent();
        
        indent.clickAuth();

       // indent.waitForIndentScreen(); 
        soft.assertEquals(expectedQty, expectedReqNo, expectedQty); 





//        // 4. Fetch Automatically Filled Data
//
//        String actualQty = indent.getIndentQty(); 
//
//        String actualTotalQty = indent.getIndentTotalQty();
//
//        String actualItem = indent.getIndentItem();
//
//        String actualGodown = indent.getIndentGodown();
//
//        String actualDepartment = indent.getIndentDepartment();
//
//
//        logger.info("Expected Requisition Qty: " + expectedQty);
//
//        logger.info("Actual Indent Qty: " + actualQty);
//
//        logger.info("Actual Indent Total Qty: " + actualTotalQty);
//
//        logger.info("Actual Indent Item: " + actualItem);
//
//        logger.info("Actual Indent Godown: " + actualGodown);
//
//        logger.info("Actual Indent Department: " + actualDepartment);
//
//
//        // 5. Validate Automatically Fetched Data
//
//        soft.assertEquals(
//                actualQty,
//                expectedQty,
//                "Requisition Qty not fetched correctly" 
//        );
//
//        soft.assertEquals(
//                actualTotalQty,
//                expectedQty,
//                "Indent Total Qty is incorrect"
//        );
//
//        soft.assertTrue(
//                actualItem.toUpperCase().contains("CLUTCH PLATE"),
//                "Requisition Item not fetched correctly"
//        );
//
//        soft.assertTrue(
//                actualGodown.toUpperCase().contains("BODAKDEV"),
//                "Requisition Godown not fetched correctly"
//        );
//
//        soft.assertEquals(
//                actualDepartment,
//                "100000003",
//                "Requisition Department not fetched correctly"
//        );
//
//
//        // 6. Enter Remarks
//
//        indent.RemarksField("Automation Testing");
//
//
//        // 7. Save Indent
//
//        indent.saveIndent();
//
//
//        logger.info("Indent saved successfully");


        // 8. Final Validation

        soft.assertAll();
    }

}
