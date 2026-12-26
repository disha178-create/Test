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

public class PurchaseQuotation
{
	WebDriver driver;
    WebDriverWait wait;
    String quotationWindowHandle;
    String approvalWindowHandle;

    CommonHelper commonHelper;
    DropdownHelper dropdownHelper;

    //==============Constructor================

    public PurchaseQuotation(WebDriver driver, WebDriverWait wait) 
    {
    	this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this);

        commonHelper = new CommonHelper(driver);
        dropdownHelper = new DropdownHelper(driver, 10); 
    }
 

    //========= Locators================

    @FindBy(id = "btnNew")
    WebElement newbtn;
    
    @FindBy(id = "txtpurchasequotationquotationno")
    WebElement quotationNo;

    @FindBy(id = "txtpurchasequotationtaxtypeid")
    WebElement taxType;

    @FindBy(id = "btnpartyid")
    WebElement vendorName;
    
    @FindBy(id = "txtpurchasequotationrefno")
    WebElement refNo;
    
    @FindBy(id = "txtpurchasequotationrefdate")
    WebElement refDate;
    
    @FindBy(id = "btnpaymenttermid")
    WebElement paymentTerm;
    
    @FindBy(id = "btnitemid0")
    WebElement itemName;
    
    @FindBy(id = "txtpurchasequotationitemtaxtype0")
    WebElement itemTaxType;
    
    @FindBy(id = "txtpurchasequotationitemqty0")
    WebElement qty;
    
    @FindBy(id = "txtpurchasequotationitemrate0")
    WebElement rate;
    
    @FindBy(id = "btntermhead0")
    WebElement bsiterm;
    
    @FindBy(id = "btnSave")
    WebElement save;
    
    @FindBy(id = "btnRefresh")
    WebElement refreshbtn;
    
    @FindBy(id = "txtpurchasequotationvendorname")
    WebElement vendortxt;
    
    
    
    //===========Open Purchase Quotation Page================

    public void openQuotationPage() 
    {
        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("http://demormc.deverp.net/app/indexlist.html?PurchaseQuotation");
        
        //quotationWindowHandle = driver.getWindowHandle();

        commonHelper.waitForElementClickable(newbtn); 
    }


    //=========New Button===========

    public void clickNewbt() 
    {
        commonHelper.click(newbtn);
    }
    
    //=========Frame Switching===============

    public void openFrame(String frame) 
    {
        driver.switchTo().defaultContent(); 

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.id(frame))); 
    }
    
    //==========Select tax type==============
    public void taxTypeDropdown(String tax)
    {
    	dropdownHelper.selectByValue(taxType, tax); 
    }
    
    
    //==========Select vendor name from the ajax===========
    public void vendorNameAjax(String vendor)
    {
    	dropdownHelper.selectLookupValue(vendorName, vendor);  
    }
    
    //==========Enter Reference Number===========
    public void enterRefNo(String refno)
    {
    	commonHelper.enterText(refNo, refno);
    } 
    
    //=========Select Reference Date=================
    public void selectRefDate()
    {
    	commonHelper.click(refDate);
    	String date="1"; 
    	String month="Jan";
    	String year="2027";
    	 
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
    	List<WebElement> datePiker=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
    	for(WebElement dt:datePiker)
    	{
    		if(dt.getText().equals(date)) 
    		{
    			dt.click();
    			break; 
    		}
    	}
    }
    
    
    //=============Select payment Term================
    public void selectPaymentTerm(String pay)
    {
    	dropdownHelper.selectLookupValue(paymentTerm, pay);
    }
    
    
    //=============select Item name from the Ajax============
    public void selectItemName(String item)
    {
    	dropdownHelper.selectLookupValue(itemName, item); 
    }
    
    //===========Selet Item tax type===========
    public void itemtaxType(String tax)
    {
    	dropdownHelper.selectByValue(itemTaxType, tax);
    }
    
    //==========Enter Qauntity============
    public void enterQty(String Qty)
	{
		commonHelper.enterText(qty, Qty);
	}
    
    //=============public void Enter rate===================
  	public void enterListRate(String Rate)
  	{
  		commonHelper.enterText(rate, Rate);
  	}
  	
  	//===========Select Business Term form the Ajax===========
  	public void selectBusinessTer(String term)
  	{
  		dropdownHelper.selectLookupValue(bsiterm, term);
  	}
  	
  	//=============Save the Quotation items=============
  	public void saveQuotation()
  	{
  		commonHelper.click(save);  
  	} 
  	
  	
  	//Purchase Quotation Approve page all actions:
  	public void openQuotationApprPage()
  	{
  		driver.switchTo().newWindow(WindowType.TAB);
  		driver.get("http://demormc.deverp.net/app/indexlist.html?PurchaseQuotationApprPend");
  	}
    
  	public void approveItem()
  	{
  		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[normalize-space()='Appr'])"))).click();
  		approvalWindowHandle = driver.getWindowHandle();
  	}
  	
  	public void authorizeRecord()
  	{
  		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"GridListRpt\"]/tbody/tr/td/a"))).click();
  	}
  	
  	public void refresh()
  	{if (approvalWindowHandle != null) { 
	        driver.switchTo().window(approvalWindowHandle);
	    }
	    driver.switchTo().defaultContent();
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("btnRefresh"))).click();
  	}
  	
  	//Back to purchase Quotation
  	public void backToPurchaseQuotation()
  	{
  		driver.switchTo().window(quotationWindowHandle);
   	    driver.switchTo().defaultContent();
  	}
  	
  	public void backToQuotationFrame() {
  		backToPurchaseQuotation();
  		new WebDriverWait(driver, java.time.Duration.ofSeconds(15))
        .until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("ifrmodal2"))); 
  	}
  	
 
  	//============Get Methods===============
  	public String getQuotationNo()
  	{
  		return quotationNo.getAttribute("value"); 
  	}
  	
  	//======get tax type=======
  	public String getTaxType()
  	{
  		return taxType.getAttribute("value");   
  	}
    
    
    //==========Wait for quotation number is empty=================
  	public void waitForQuotationNo()
  	{
  		wait.until(ExpectedConditions.attributeToBeNotEmpty(quotationNo, "value")); 
  	}
  	 
  	
  	//========get vendor name===========
  	public String getVendorName()
  	{
  		return vendorName.getAttribute("value");
  	}
  	
  	//===========Get Reference Number============
  	public String getReferenceNo()
  	{
  		return refNo.getAttribute("value").trim();
  	}
  	
  	//============Get Reference date============
  	public String getReferenceDate()
  	{
  		return refDate.getAttribute("value");  
  	}
  	
  	//===========Get Payment term============
  	public String getPaymentTerm()
  	{
  		return paymentTerm.getAttribute("value");  
  	}
  	
  	//===========Get Item Name============
  	public String getItemName()
  	{
  		return itemName.getAttribute("value");
  	}
  	
  	//===========Get Item Tax type============
  	public String getItemTax()
  	{
  		return itemTaxType.getAttribute("value");
  	}
  	
  	//===========Get Quantity============
  	public String getQty()
  	{ 
  		return qty.getAttribute("value").trim();
  	}
  	
  	//===========Get List rate============
  	public String getRate()
  	{
  		return rate.getAttribute("value"); 
  	}
  	
  	//===========Get Business term============
  	public String getBusinessTerm()
  	{
  		return bsiterm.getAttribute("value");
  	}
  	
  	//===========Get Save button============
  	public boolean getSave()
  	{
  		return save.isDisplayed();  
  	}

  	
  	public String vendorTextbox()
  	{
  		return vendortxt.getAttribute("value"); 
  	}
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
//  	public void checkAjaxValues() 
//  	{
//
//  	    System.out.println("===== VENDOR ====="); 
//  	    System.out.println(vendorName.getAttribute("value"));
//  	    System.out.println("Parent: " +
//  	            vendorName.findElement(By.xpath("(//span[@class='input-group-btn'])[1]")).getAttribute("value"));
//
//
//  	}
  	
  	
  	
  	
    	
    
    
    

	
}

