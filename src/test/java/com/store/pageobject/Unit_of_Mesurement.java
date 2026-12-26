package com.store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;


public class Unit_of_Mesurement {

    public WebDriver driver;
    public WebDriverWait wait;
    CommonHelper commonHelper;
    DropdownHelper dropdownHelper;
	

    
    //=========== 2. Constructor============

    public Unit_of_Mesurement(WebDriver driver,WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this);
        
		commonHelper = new CommonHelper(driver);
		
		dropdownHelper = new DropdownHelper(driver , 10);
		
		 
    } 
    
    //================== 1. Locators using Page Factory===============

    @FindBy(id = "btnNew")
     WebElement newbtn;

    @FindBy(id = "ifrmodal2")
     WebElement frame1;

    @FindBy(xpath = "//div[@id='devToolBar']//button[@id='btnSave']")
     WebElement savebtn;

    @FindBy(xpath="//b[normalize-space()='X']")
    WebElement closeBrowser;
    
    @FindBy(id = "txtuommstuom")
     WebElement UOMnm;

    @FindBy(id = "txtuommstcf")
     WebElement CF;

    @FindBy(id = "txtuommstuqc")
     WebElement UQC;

    @FindBy(id = "txtuommststatus")
     WebElement status;


   

    //======== Open Page URL===========
    
    public void openUOMPage() {
    	
    	driver.switchTo().newWindow(WindowType.TAB);
		driver.get("http://demormc.deverp.net/App/IndexList.html?UomMst");
		commonHelper.waitForElementClickable(newbtn);
	} 

    // ============== Click on NEW button================

    public void openNewbtn()
    {
    	commonHelper.click(newbtn);
    }


    // ================= Switch to iframe=================

    public void openFrame(String frame1)
    {
    	commonHelper.switchToFrame(frame1);
    }



    // =================Enter UOM name====================

    public void UOMname(String nm) 
    {
    	 commonHelper.enterText(UOMnm, nm);
    }


    // ===============Enter CF==========

    public void UOMCF(String c)
    {
    	commonHelper.enterText(CF, c);
    }


    // ============== Select UQC==================

    public void UQCAjax(String nm)
    {
    	dropdownHelper.selectByValue(UQC, nm);
    }

    //============== Select Status=============

    public void seStatus(String nm)
    {
    	dropdownHelper.selectByValue(status, nm);
    }

    // ===============Save UOM===================

//    public void saveLocation()
//    {
//    	 wait.until(ExpectedConditions.elementToBeClickable(savebtn)).click();
//    }


}
