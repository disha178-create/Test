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

//import com.store.testcases.BaseClass;

public class LocationPage {

    WebDriver driver;
    WebDriverWait wait;
    CommonHelper commonHelper;
	
	DropdownHelper dropdownHelper;
	SoftAssert soft;
    
    //==============1. Constructor===============

    public LocationPage(WebDriver driver,WebDriverWait wait) 
    {

        this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this); 
        commonHelper = new CommonHelper(driver);
		dropdownHelper = new DropdownHelper(driver , 10);
		
		 
		soft = new SoftAssert();
    }  
    
    
    //===========2.Locators============
    @FindBy(id = "btnNew")
    WebElement newbtn;

    @FindBy(id = "ifrmodal2")
    WebElement frame;

    @FindBy(id = "btnSave")
    WebElement savebtn;

    @FindBy(xpath = "//b[normalize-space()='X']")
    WebElement closebrowser;

    @FindBy(id = "txtlocationmastergodownid")
    WebElement godownid;

    @FindBy(id = "txtlocationmasterlocation")
    WebElement location;

    @FindBy(id = "btnlocationtypeid")
    WebElement dropdown1;

    @FindBy(xpath = "//td[normalize-space()='Ahmedabad']")
    WebElement ahme;

    @FindBy(id = "txtlocationmasterbin")
    WebElement bin;

    @FindBy(id = "txtlocationmasterrej")
    WebElement rej;

    @FindBy(id = "txtlocationmasterstatus")
    WebElement status;

    @FindBy(id = "txtlocationmasterdescription")
    WebElement description;
    
    
    
   

    // ============3. Open Location Master in a new tab================
    
    public void openLocationPage()
    {
    	driver.switchTo().newWindow(WindowType.TAB);
        driver.get("http://demormc.deverp.net/app/indexlist.html?LocationMaster");
    }

        
   
    // ============4. Click on NEW button=============

    public void clickNewBtn() 
    {
    	commonHelper.click(newbtn);
    }


    // ================5. Switch to iframe============

    public void openFrame(String frame1)
    {
    	commonHelper.switchToFrame(frame1);
    }


    // ==============6. Select Godown===================

    public void GodownAjax(String gnm) 
    {
        dropdownHelper.selectByValue(godownid, gnm);
    }


    // ============7. Enter Location Name===================

    public void LocationName(String name)
    {
        commonHelper.enterText(location, name);
    }


    // ============8. Click Location Type dropdown icon===================

    public void ClickOnIcon(String grp)
    {
        dropdownHelper.selectLookupValue(dropdown1, grp);
    }


    // ==============9. Select Ahmedabad=============

    public void SelectFromDp() 
    {
        commonHelper.click(ahme);
    }


    // ===========10. Click Bin field=============

    public void ClickBin() 
    {
        commonHelper.click(bin);
    }


    //=========== 11. Click Rejected field=================

    public void ClickRej()
    {
        commonHelper.click(rej);
    }


    // =================12. Enter Description===================

    public void EnterDesc(String desc) 
    {
        commonHelper.enterText(description, desc);
        
    }


    // ============13. Select Status================

    public void seStatus(String nm)
    {
        dropdownHelper.selectByValue(status, nm);
    }
    

    //============== 14. Save Location Master record==================

//    public void clickLocation() 
//    {
//        wait.until(ExpectedConditions.elementToBeClickable(savebtn)).click();
//    }
    
}