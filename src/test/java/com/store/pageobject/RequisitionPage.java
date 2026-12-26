
package com.store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;

public class RequisitionPage {

    WebDriver driver;
    WebDriverWait wait;

    CommonHelper commonHelper;
    DropdownHelper dropdownHelper;

    // Constructor

    public RequisitionPage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this);

        commonHelper = new CommonHelper(driver);
        dropdownHelper = new DropdownHelper(driver, 10); 
    }
 

    // Locators

    @FindBy(id = "btnNew")
    WebElement newbtn;

    @FindBy(id = "txtrequisitionhdrrequisitionno")
    WebElement requisitionno;

    @FindBy(id = "btngodownid")
    WebElement godownid;

    @FindBy(id = "txtrequisitionhdrdeptid")
    WebElement deptid;

    @FindBy(id = "btnrequserid")
    WebElement requbtn;

    @FindBy(id = "btnitemid0")
    WebElement itembtn;

    @FindBy(id = "txtrequisitionitemqty0")
    WebElement qty;

    @FindBy(id = "btnSave")
    WebElement save;

    @FindBy(id = "btnAuth")
    WebElement authorize;

    @FindBy(id = "btnAction")
    WebElement action;

    @FindBy(xpath = "//div[@class='dropdown open']//a[@class='btn btn-warning'][normalize-space()='Indent']")
    WebElement Indentbtn;


    // Open Requisition Page

    public void openRequisitionPage() 
    {
        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("https://nakshatra.deverp.net/app/indexlist.html?RequisitionHdr");

        commonHelper.waitForElementClickable(newbtn);
    }


    // New Button

    public void clickNewbt() 
    {
        commonHelper.click(newbtn);
    }


    // Frame Switching

    public void openFrame(String frame) 
    {
        driver.switchTo().defaultContent(); 

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.id(frame))); 
    }


    // Required By

    public void requiredBy(String reqby) 
    {
        commonHelper.waitForElementClickable(requbtn);

        dropdownHelper.selectLookupValue(requbtn, reqby); 
    }


    // Department

    public void depatment(String dept) 
    {
        dropdownHelper.selectByValue(deptid, dept); 
    } 


    // Godown

    public void godown(String godown) 
    {
        dropdownHelper.selectLookupValue(godownid, godown); 
    } 


    // Item

    public void itemName(String item)
    {
        dropdownHelper.selectLookupValue(itembtn, item.trim());
    }


    // Quantity

    public void enterQty(String iqty) 
    {
        commonHelper.enterText(qty, iqty);
    }


    // Save

    public void saveAllActions() 
    {
    	commonHelper.click(save); 
    }


    // Authorize

    public void authButton() 
    {
        commonHelper.click(authorize);
    }


    // Action Button

    public void actionButton() 
    {
        commonHelper.click(action); 
    }


    // Click Indent

    public void clickIndentbtn() 
    {
        commonHelper.waitForElementClickable(Indentbtn);

        commonHelper.click(Indentbtn);
    }


    // Get Requisition Number

    public String getRequisitionNumber() {

        wait.until(d ->
                requisitionno.getAttribute("value") != null &&
                !requisitionno.getAttribute("value").trim().isEmpty());

        return requisitionno.getAttribute("value").trim();
    }


    // Get Requisition Qty

    public String getQty() 
    {
        return qty.getAttribute("value").trim();
    }

}
