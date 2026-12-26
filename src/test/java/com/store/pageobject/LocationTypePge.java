package com.store.pageobject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;


public class LocationTypePge  {
	
		WebDriver driver;
	    WebDriverWait wait;
	    CommonHelper commonHelper;
	    DropdownHelper dropdownHelper;
		
	    
	    //==============1. Constructor===============
	
	    public LocationTypePge(WebDriver driver, WebDriverWait wait)
		{
			this.driver = driver;
			this.wait = wait;
		
			PageFactory.initElements(driver, this);
		
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
			commonHelper = new CommonHelper(driver);
			
			dropdownHelper = new DropdownHelper(driver , 10);
			
			
		}   

 
    
	  //===========2.Locators============
	    @FindBy(id = "btnNew")
	    WebElement newbtn;
	    
	    @FindBy(xpath="//button[normalize-space()='Export']")
	    WebElement Export;
	
	    @FindBy(id = "ifrmodal2")
	    WebElement frame;
	
	    @FindBy(id = "btnSave")
	    WebElement savebtn;
	
	    @FindBy(xpath = "//b[normalize-space()='X']")
	    WebElement closebrowser;
	    
	    @FindBy(id="txtlocationtypemasterlocationtype")
	    WebElement locationType;
	    
	    @FindBy(id="txtlocationtypemasterbin")
	    WebElement Bin;
	    
	    @FindBy(id="txtlocationtypemasterstatus")
	    WebElement Status;
	    
	    
	    //=============================================
	    //		  Perform the Actions
	    //=============================================
	    
	    // ============3. Open Location Type Master in a new tab================

	    public void openLocationTypePage() {
			driver.switchTo().newWindow(WindowType.TAB);
			driver.get("http://demormc.deverp.net/app/indexlist.html?LocationTypeMaster");
			commonHelper.waitForElementClickable(newbtn);
		}

	         
	    // ============4. Click on NEW button=============

	    public void clickNewBtn() 
	    {
	        commonHelper.click(newbtn);
	    }

	    
	    // ================5. Switch to iframe============

	    public void openFrame(String frameName)
	    {
	        commonHelper.switchToFrame(frameName);
	    }

	    
	    public void EnterLocationtype(String type)
	    {
	    	commonHelper.enterText(locationType, type);
	    }
	    
	    public void ClickBin()
	    {
	    	commonHelper.click(Bin);
	    }
	    
	    public void seStatus(String nm)
	    {
	        dropdownHelper.selectByValue(Status, nm);
	    }
	     

}
