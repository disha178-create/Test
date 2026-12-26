package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.store.pageobject.PaymentTerm;

public class TC_PaymentTerm extends BaseClass {

    PaymentTerm pay;

    @BeforeMethod
    public void setupPage() {
        pay = new PaymentTerm(driver, wait);
    }

    @Test
    public void verifyPageOpen() 
    {
        pay.openPaymentTermPage();
        pay.clickNewButton();
        pay.switchToFrame("ifrmodal2"); 
        pay.enterPaymentTerm("Payment Within days");
        pay.enterDays("15 Days");
        
    }     
}
