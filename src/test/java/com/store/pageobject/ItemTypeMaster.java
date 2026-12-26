package com.store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;
//import com.store.utilities.Dropdown_Helper;

public class ItemTypeMaster {
	
	
		WebDriver driver;
		WebDriverWait wait;
		CommonHelper commonHelper;
		//Dropdown_Helper dropdown;
		DropdownHelper dropdownHelper;
		SoftAssert soft;
	
		
		//=========== 2. Constructor============
	
	    public ItemTypeMaster(WebDriver driver,WebDriverWait wait) {
	
	        this.driver = driver;
	        this.wait = wait;
	
	        PageFactory.initElements(driver, this);
	        
			commonHelper = new CommonHelper(driver);
			dropdownHelper = new DropdownHelper(driver , 10);
			
			//dropdown=new Dropdown_Helper(driver); 
			soft = new SoftAssert();
	    }
	    
	    //================== 1. Locators using Page Factory===============
	    @FindBy(id = "btnNew")
	     WebElement newbtn;
	
	    @FindBy(id = "ifrmodal2")
	     WebElement frame1;
	    
	    @FindBy(id="txtitemtypemasteritemtypecode")
	    WebElement TypeCode;
	    
	    @FindBy(id="txtitemtypemasteritemtypename")
	    WebElement TypeName;
	    
	    @FindBy(id="txtitemtypemasterremarks")
	    WebElement Remarks;
	    
	    @FindBy(id="txtitemtypemasterstatus")
	    WebElement Status;
	    
	    
	    
//======== Open Page URL===========
	    
	    public void openItemTypeMasterPage() {
	    	
	    	driver.switchTo().newWindow(WindowType.TAB);
			driver.get("http://demormc.deverp.net/app/indexlist.html?ItemTypeMaster");
			commonHelper.waitForElementClickable(newbtn);
		} 

	    // ============== Click on NEW button================

	    public void openNewbtn()
	    {
	    	commonHelper.click(newbtn);
	    	soft.assertTrue(newbtn.isDisplayed(), "Pass:New button is display");
	    }


	    // ================= Switch to iframe=================

	    public void openFrame(String frame1) 
	    {
	    	commonHelper.switchToFrame(frame1);
	    }
	    
	    
	  //=============Enter Group Code==================
	    public void Grpcode(String code) 
	    {
	    	commonHelper.enterText(TypeCode, code);
	    }
	    
	    
	    //=============Enter Group Name=================
	    public void EnterItemName(String name)
	    {
	    	commonHelper.enterText(TypeName, name);
	    } 
	    
	    
	    //=============Enter Remarks Field value===========
	    public void EnterRemarks(String remarks)
	    {
	    	commonHelper.enterText(Remarks, remarks);
	    }
	    
	    
	    //===============Select Status from the dropdown===============
	    public void SelectStatus(String status)
	    {
	    	dropdownHelper.selectByValue(Status, status);
	    }
	   

}
