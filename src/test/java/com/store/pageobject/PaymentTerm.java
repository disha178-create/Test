package com.store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.store.utilities.CommonHelper;




public class PaymentTerm {

	WebDriver driver;
	WebDriverWait wait;
	CommonHelper commonHelper;
	

	  //==============1. Constructor===============
		public PaymentTerm(WebDriver driver, WebDriverWait wait) {
			this.driver = driver; 
			this.wait = wait;
			PageFactory.initElements(driver, this);
			
			commonHelper = new CommonHelper(driver);
			
			 
		} 
	
		
		
		//===========2.Locators============
		@FindBy(id = "btnNew")
		WebElement newbtn;
		
		@FindBy(id = "txtpaymenttermmstpaymentterm")
		WebElement payment;
	
		@FindBy(id = "txtpaymenttermmstdays")
		WebElement days;
		
		 
	    //=============================================
	    //		  Perform the Actions
	    //=============================================
	    
	    // ============3. Open Payment Term in a new tab================

		public void openPaymentTermPage() {
			driver.switchTo().newWindow(WindowType.TAB);
			driver.get("http://demormc.deverp.net/app/indexlist.html?PaymentTermMst");
			commonHelper.waitForElementClickable(newbtn);
		}
	
		public void clickNewButton() {
			commonHelper.click(newbtn);
		}
	
		public void switchToFrame(String frameName) {
			commonHelper.switchToFrame(frameName);
		} 
		
		
		public void enterPaymentTerm(String text)
		{
			commonHelper.enterText(payment, text);
		}
		
		public void enterDays(String day)
		{
			commonHelper.enterText(days, day);
		}
}