package com.store.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;

public class Inquiry_Page 
{
		WebDriver driver;
		WebDriverWait wait;
		CommonHelper commonHelper;
	    DropdownHelper dropdownHelper;

		//================Constructor============
		public Inquiry_Page(WebDriver driver,WebDriverWait wait)
		{
			this.driver=driver;
			this.wait=wait;
			PageFactory.initElements(driver, this);
			commonHelper = new CommonHelper(driver);
	        dropdownHelper = new DropdownHelper(driver, 10);  
		}
		
		
		//==============Locators=============
		@FindBy(id = "txtinquiryhdrinquiryno")
	    WebElement inquiryNo;
		
		@FindBy(id = "btnNew")
	    WebElement newbtn;
		
	    @FindBy(id = "btnSave")
	    WebElement Save;
	    
	    @FindBy(id="btnitemid0")
	    WebElement itemName;
	    
	    @FindBy(id="txtinquiryitemhsncode0")
	    WebElement hsnCode;
	    
	    @FindBy(id="txtinquiryhdrexpirydate")
	    WebElement expirydate;
	    
	    @FindBy(id="txtinquiryitemqty0")
	    WebElement Qty;
	    
	    @FindBy(id="btnpartyid0")
	    WebElement vendorName;
	    
	    @FindBy(id="txtinquirypartysubmitby0")
	    WebElement submitBy;
	    
	    @FindBy(id="txtinquiryhdrremarks")
	    WebElement remarks;
	    
	    @FindBy(id = "btnAuth")
	    WebElement authorize;
	    
	    //===========Perform Actions==============
	    public void openInquiryPage() 
	    {
	        driver.switchTo().newWindow(WindowType.TAB);

	        driver.get("http://demormc.deverp.net/app/indexlist.html?InquiryHdr");
	        
	        wait.until(ExpectedConditions.visibilityOf(newbtn));
	        
	        //driver.findElement(By.id("newbtn")).click();
	        //commonHelper.waitForElementClickable(newbtn);
	    }
	    
	    public void clickNewbt() 
	    {
	    	wait.until(ExpectedConditions.elementToBeClickable(newbtn)).click();
	    }
	    
	    public void openFrame(String frame)
	    {
	    	wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame));
	    }
	    
	 
	    public void selectExpiryDate()
	    {
	    	commonHelper.click(expirydate);
	    	//wait.until(ExpectedConditions.elementToBeClickable(expirydate)).click();
	   
	    	String year="2026";
	    	String month="Dec"; 
	    	String date="17";
	    	
	    	while(true)
	    	{
	    		Select monthselect=new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
	    		Select yearselect=new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
	    		String cmon=monthselect.getFirstSelectedOption().getText();
	    		String cyear=yearselect.getFirstSelectedOption().getText();
	    		if(cmon.equals(month) && cyear.equals(year))
	    		{
	    			break;
	    		}
	    		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"))).click();
	    	}
	    	List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
	    	for(WebElement dt:dates)
	    	{
	    		if(dt.getText().equals(date))
	    		{
	    			dt.click();
	    			break;
	    		}
	    	}
	    }
	    
	    
	    
	    public void itemNameAjax(String ajax)
	    {
	    	wait.until(ExpectedConditions.elementToBeClickable(itemName)).click();

    	    // Dynamic XPath
    	    By item = By.xpath(
    	        "//table[@id='gvSelectList']//tr//td[normalize-space()='" + ajax + "']"
    	    );

    	    // Wait for AJAX result and click
    	    WebElement itemnm = wait.until(
    	        ExpectedConditions.elementToBeClickable(item) 
    	    );

    	    itemnm.click();
	    }
	    
	    
	    public void enterQty(String qty)
	    {
	    	wait.until(ExpectedConditions.visibilityOf(Qty)).sendKeys(qty); 
	    }
	    
	    
	    //============Vendor name ajax===========
	    public void vendorNameAjax(String ajax)
	    {
	    	 wait.until(ExpectedConditions.elementToBeClickable(vendorName)).click();

	    	    // Dynamic XPath
	    	    By vendorLocator = By.xpath(
	    	        "//table[@id='gvSelectList']//tr//td[normalize-space()='" + ajax + "']"
	    	    );

	    	    // Wait for AJAX result and click
	    	    WebElement vendor = wait.until(
	    	        ExpectedConditions.elementToBeClickable(vendorLocator) 
	    	    );

	    	    vendor.click();   
	    }
	    
	    //=========Submit By Dropdown============
	    public void submitBY(String value)
	    {
	    	WebElement dp=wait.until(ExpectedConditions.elementToBeClickable(submitBy));
	    	Select se=new Select(dp);
	    	se.selectByValue(value);
	    }
	    
	    //=============Enter Remarls field=============
	    public void enterRemarks(String remark)
	    {
	    	wait.until(ExpectedConditions.visibilityOf(remarks)).sendKeys(remark);
	    }
	    
	    //==============Save all actions=============
	    public void save()
	    {
	    	wait.until(ExpectedConditions.elementToBeClickable(Save)).click();  
	    }
	    
	    //===========Authorize the record===========
	    public void authBtn()
	    { 
	    	wait.until(ExpectedConditions.elementToBeClickable(authorize)).click();
	    }
	    
	    
	    //===============Get Methods===========
	 // Inquiry Number
	    public String getinquiryNo() {
	        return inquiryNo.getAttribute("value").trim();
	    }

	    // Expiry Date
	    public String getExpiryDate() {
	        return expirydate.getAttribute("value").trim();
	    }

	    // Item Name
	    public String getItemName() {
	        return itemName.getAttribute("value");
	    }

	    //HSN code
	    public String HSNCode()
	    {
	    	return hsnCode.getAttribute("Value");
	    }
	    
	    // Quantity
	    public String getQty() {
	        return Qty.getAttribute("value").trim();
	    }

	    // Vendor Name
	    public String getVendorName() {
	        return vendorName.getAttribute("value");
	    }

	    // Submit By
	    public String getSubmitBy() {
	        return new Select(submitBy).getFirstSelectedOption().getText();
	    }

	    // Remarks
	    public String getRemarks() {
	        return remarks.getAttribute("value").trim();
	    }
	    
	    public void waitForInquiryNo() {
	        wait.until(ExpectedConditions.attributeToBeNotEmpty(
	        		inquiryNo, "value"));
	    }
	    
	    public void waitForHSNCode() {
	        wait.until(ExpectedConditions.attributeToBeNotEmpty(
	        		hsnCode, "value"));
	    }
}
