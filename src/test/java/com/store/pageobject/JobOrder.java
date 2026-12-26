package com.store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;

public class JobOrder
{
	WebDriver driver;
    WebDriverWait wait;

    CommonHelper commonHelper;
    DropdownHelper dropdownHelper;
    

    // Constructor

    public JobOrder(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this);

        commonHelper = new CommonHelper(driver);
        dropdownHelper = new DropdownHelper(driver, 10); 
    }
    
    // Locators
    
    @FindBy(id = "btnNew")
    WebElement newbtn;

    @FindBy(id = "txtjobmstjobtype")
    WebElement jobType;

    @FindBy(id = "txtjobmstjobname")
    WebElement jobName;
    
    @FindBy(id = "btnpartyid")
    WebElement printerName;

    @FindBy(id = "btnorderby")
    WebElement orderBy;

    @FindBy(id = "txtjobmstrefno")
    WebElement refNo;
    
    @FindBy(id = "txtjobmstfroller")
    WebElement fabRoll;

    @FindBy(id = "txtjobmstsroller")
    WebElement supRoll;

    @FindBy(id = "txtjobmstcommoncyl")
    WebElement commonRoll;
    
    @FindBy(id = "txtjobmstjobrate")
    WebElement fabRate;

    @FindBy(id = "txtjobmstrepeatheight")
    WebElement height;

    @FindBy(id = "txtjobmststepwidth")
    WebElement width;
    
    @FindBy(id = "txtjobmstrepeat")
    WebElement repeat;

    @FindBy(id = "txtjobmststep")
    WebElement coil;

    @FindBy(id = "btngodownid")
    WebElement godownid;
    
	
}
