package com.store.pageobject;

import java.time.Duration;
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

public class PurchaseOrder
{
		WebDriver driver;
	    WebDriverWait wait;
	    String quotationWindowHandle;
	    String approvalWindowHandle;

	    CommonHelper commonHelper;
	    DropdownHelper dropdownHelper;

	    //==============Constructor================

	    public PurchaseOrder(WebDriver driver, WebDriverWait wait) 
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
	    
	    @FindBy(id="txtpohdrpono")
	    WebElement PONo;
	    
	    @FindBy(id="txtpohdrvaliddate")
	    WebElement validDate;
	    
	    @FindBy(id="btnpartyid")
	    WebElement vendorName;
	    
	    @FindBy(id="btntaxclassid")
	    WebElement TaxType;
	    
	    @FindBy(id="txtpohdrestdate")
	    WebElement EstDate;
	    
	    @FindBy(id = "txtpohdrrefno")
	    WebElement refNo;
	    
	    @FindBy(id = "txtpohdrrefdate")
	    WebElement refDate;
	    
	    @FindBy(id="btnitemid0")
	    WebElement itemName;
	    
	    @FindBy(id="txtpoitemlistrate0")
	    WebElement Rate;
	    
	    @FindBy(id="txtpoitemqty0")
	    WebElement Qty;
	    
	    @FindBy(id="btnNewPOBT")
	    WebElement bsiAdd;
	    
	    @FindBy(id="btntermhead0")
	    WebElement bsiterm;
	    
	    @FindBy(id="txtpohdrremarks")
	    WebElement Remark;
	    
	    @FindBy(id="btnuserid")
	    WebElement HandledBy;
	    
	    @FindBy(id = "btnSave")
	    WebElement save;
	    
	    @FindBy(id = "btnAuth")
	    WebElement auth;
	    
	    @FindBy(id = "btnitemid1")
	    WebElement item2;
	    
	    @FindBy(id = "txtpoitemlistrate1")
	    WebElement Listrate2;
	    
	    @FindBy(id = "txtpoitemqty1")
	    WebElement Qty2;
	    
	    @FindBy(id = "btnitemid2")
	    WebElement item3;
	    
	    @FindBy(id = "txtpoitemlistrate2")
	    WebElement Listrate3;
	    
	    @FindBy(id = "txtpoitemqty2")
	    WebElement Qty3;
	    
	    //===========Open Purchase Order Page================

	    public void openPurchaseOrderPage() 
	    {
	        driver.switchTo().newWindow(WindowType.TAB);

	        driver.get("http://demormc.deverp.net/App/IndexList.Html?POHdr");
	        
	        quotationWindowHandle = driver.getWindowHandle();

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
	    
	    //============Select Estimate Date===========
	    public void selectValidDate()
	    {
	    	commonHelper.click(validDate);
	    	String date="15"; 
	    	String month="Dec";
	    	String year="2026";
	    	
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
	    
	    //==========Select tax type==============
	    public void taxTypeDropdown(String tax)
	    {
	    	dropdownHelper.selectLookupValue(TaxType, tax); 
	    }
	    
	    
	    //============Select Estimate Date===========
	    public void selectEstDate()
	    {
	    	commonHelper.click(EstDate);
	    	String date="1"; 
	    	String month="Dec";
	    	String year="2026";
	    	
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
	    
	    
	    
	    
	    
	  
	    
	    //==============Select Item Name from the ajax=============
	    public void selectItemName(String item)
	    {
	    	dropdownHelper.selectLookupValue(itemName, item);
	    }
	    
	    //=============Enter List Rate=============
	    public void enterRate(String rate)
	    {
	    	commonHelper.enterText(Rate, rate);
	    }
	    
	    
	    //==============Enter Quantity============
	    public void enterqty(String qty)
	    {
	    	commonHelper.enterText(Qty, qty);
	    }
	    
	    
	    
	  //==============Select Item Name for row 2 from the ajax=============
	    public void selectItemNameTwo(String item)
	    {
	    	dropdownHelper.selectLookupValue(item2, item);
	    }
	    
	    //=============Enter List Rate=============
	    public void enterRateTwo(String rate)
	    {
	    	commonHelper.enterText(Listrate2, rate);
	    }
	    
	    
	    //==============Enter Quantity============
	    public void enterqtyTwo(String qty)
	    {
	    	commonHelper.enterText(Qty2, qty);
	    }
	    
	    
	  //==============Select Item Name from the ajax=============
	    public void selectItemNameThree(String item)
	    {
	    	dropdownHelper.selectLookupValue(item3, item);
	    }
	    
	    //=============Enter List Rate=============
	    public void enterRateThree(String rate)
	    {
	    	commonHelper.enterText(Listrate3, rate);
	    }
	    
	    
	    //==============Enter Quantity============
	    public void enterqtyThree(String qty)
	    {
	    	commonHelper.enterText(Qty3, qty);
	    }
	    
	    //==========Bussiness term click term===========
	    public void termAdd()
	    {
	    	commonHelper.click(bsiAdd);
	    }
	    
	    //============Select Bussiness term=============
	    public void selectBusinessTer(String term)
	  	{
	  		dropdownHelper.selectLookupValue(bsiterm, term); 
	  	}
	    
	    
	    //============Enter Remaks field=============
	    public void enterRemark(String remark)
	    {
	    	commonHelper.enterText(Remark, remark); 
	    }
	    
	    
	    //==========Select Handled by value============
	    public void selectHandledBy(String handle)
	    {
	    	dropdownHelper.selectLookupValue(HandledBy, handle);
	    }
	    
	    //=============Save the Quotation items=============
	  	public void savePurchaseOrder()
	  	{
	  		commonHelper.click(save);  
	  	} 
	  	
	  	//===========Authorized the record==========
	  	public void authorizeRecord()
	  	{
	  		commonHelper.click(auth);  
	  	}
	  	
	  	
	  	
	  	
	  	//========Wait for Order number Visible=============
	  	public void waitForOrderNo()
	  	{
	  		wait.until(ExpectedConditions.attributeToBeNotEmpty(PONo, "value"));
	  	}
	  	
	  	//==========Get Purchase Order Number===========
	  	public String getPONo()
	  	{
	  		return PONo.getAttribute("value");
	  	}
	  	
	  	//===========Get valid date=========
	  	public String getvalidDate()
	  	{
	  		return validDate.getAttribute("value");
	  	}
	  	
	  	//============Get Tax Type===============
	  	public String getTaxType()
	  	{
	  		return TaxType.getAttribute("value"); 
	  	}
	  	
	  	//==============Get Estimate Date=============
	  	public String getEstDate()
	  	{
	  		return EstDate.getAttribute("value");
	  	}
	  	
	  	//=============Get Vendor name==============
	  	public String getVendorName()
	  	{
	  		return vendorName.getAttribute("value");
	  	}
	  	
	  	//==========Get Reference Number=============
	  	public String getRefNo()
	  	{
	  		return refNo.getAttribute("value").trim();
	  	}
	  	
	  	//============Get Reference Date=============
	  	public String getRefDate()
	  	{
	  		return refDate.getAttribute("value");
	  	}
	  	
	  	//============Get Item Name============
	  	public String getItemName()
	  	{
	  		return itemName.getAttribute("value");
	  	}
	    
	  	//==========Get List Rate=============
	  	public String getListRate()
	  	{
	  		return Rate.getAttribute("value").trim();
	  	}
	  	
	  	//==========Get Quantity=============
	  	public String getQty()
	  	{
	  		return Qty.getAttribute("value").trim();
	  	}
	  	
	  	//==========Get Business Term============
	  	public String getTerm()
	  	{
	  		return bsiterm.getAttribute("value");
	  	}
	    
	    
	  	
	  	
	  	
	  	
	  	public void addItemRows(int rowCount)
	  	{
	  	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 

	  	    By itemRows = By.xpath("//button[@id='btnNewPOITEM']");

	  	    By addButton = By.xpath("//*[normalize-space(text())='+']");

	  	    for (int i = 0; i < rowCount; i++) 
	  	    {
	  	        int beforeCount = driver.findElements(itemRows).size();

	  	        WebElement plus = wait.until(
	  	            ExpectedConditions.elementToBeClickable(addButton)
	  	        );

	  	        plus.click();

	  	        wait.until(d -> d.findElements(itemRows).size() > beforeCount);
	  	    }
	  	}
	    
	
	 // ============ Add Item Row ============

	  	public void addItemRow(int count)
	  	{
	  	    for (int i = 0; i < count; i++)
	  	    {
	  	        WebElement addButton = driver.findElement(
	  	            By.xpath("//button[@id='btnNewPOITEM']")
	  	        );

	  	        addButton.click();
	  	    } 
	  	}
}	
