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

public class ProformaInvoice
{
	WebDriver driver;
	WebDriverWait wait;
	
	 CommonHelper commonHelper;
	 DropdownHelper dropdownHelper;
	
	//Constructor:
	public ProformaInvoice(WebDriver driver,WebDriverWait wait)
	{
		this.driver=driver;
		this.wait=wait;
		
		PageFactory.initElements(driver, this);
		commonHelper = new CommonHelper(driver);
        dropdownHelper = new DropdownHelper(driver, 10);
        
//        ItemGrid grid = new ItemGrid(driver, wait,
//                By.id("btnNewProformaInvItem"),            // + button no locator (niche note jovo)
//                "btnitemid0",                    // item search button prefix
//                "txtproformainvitemqty0",        // qty prefix
//                "txtproformainvitemlistrate0");   // list rate prefix (na joiye to null)
                
	}
	
	
	//===========Locators============
	@FindBy(id = "btnNew")
    WebElement newbtn;
	
	 @FindBy(id = "txtproformainvhdrproinvoiceno")
	 WebElement Proformano;
	
	@FindBy(id="txtproformainvhdrdate")
	WebElement date;
	
	@FindBy(id="txtproformainvhdrinvoicetypeid")
	WebElement Taxtype;
	
	@FindBy(id="btnquotationid")
	WebElement quotation;
	
	@FindBy(id="btnpartyid")
	WebElement party;
	
	@FindBy(id="txtproformainvhdrpono")
	WebElement POno;
	
	@FindBy(id="txtproformainvhdrpodate")
	WebElement POdate;
	
	@FindBy(id="btnitemid0")
	WebElement itemName;
	
	@FindBy(id="txtproformainvitemqty0")
	WebElement enterQty;
	
	@FindBy(id="txtproformainvitemlistrate0")
	WebElement listRate;
	
	@FindBy(id="btntermhead0")
	WebElement businessterm;
	
	@FindBy(id="txtproformainvhdrremarks")
	WebElement Remarks;
	
	@FindBy(id="btnSave")
	WebElement save;
	
	
	
	//===========Actions===============
	
	public void openProformaPAge()
	{
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("http://demormc.deverp.net/app/indexlist.html?ProformaInvHdr"); 
		commonHelper.waitForElementClickable(newbtn);
	}
	
	//===============Click on New button===========
	public void newButton()
	{
		commonHelper.click(newbtn);
	}
	
	//===========Switch to frame===========
	public void openFrame(String frame)
	{
		commonHelper.switchToFrame(frame);
	}
	
	public void selectDate()
	{
		commonHelper.click(date);
		String year="2026";
		String month="Dec";
		String date="1";
		
		
		//select month year
		while(true) 
		{
			Select monthSelect = new Select(
				    driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"))
				);

				Select yearSelect = new Select(
				    driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"))
				);
				String cumo = monthSelect.getFirstSelectedOption().getText();
				String cuyr = yearSelect.getFirstSelectedOption().getText();		
		if(cumo.equals(month) && cuyr.equals(year)) 
		{
			break;
		}
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"))).click();
		}
		//select date automatically.
		List<WebElement> dt=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
		
		for(WebElement dt1: dt)
		{
			if(dt1.getText().equals(date))
			{
				dt1.click();
				break;
			}
		}
		
	}
	
	
	
	//===============Select TaxType=============
	public void selectTaxType(String tax)
	{
		dropdownHelper.selectByValue(Taxtype, tax);
	}
	
	//===========Select Quotation No form the Ajax===========
	public void selectQuotationNo(String quo)
	{
		dropdownHelper.selectLookupValue(quotation, quo);
	}
		
	
	//===========Select Quotation No form the Ajax===========
	public void selectPartyName(String Party)
	{
		dropdownHelper.selectLookupValue(party, Party);
	}
	
	
	//===========Enter PO number===========
	public void enterPONo(String po)
	{
		commonHelper.enterText(POno, po);
	}
	
	//===========Select PO date from the dropdown===========
	public void enterPODate()
	{
		commonHelper.click(POdate); 
		String date="10";
		String Month="Dec";
		String Year="2026";
		
		//====Select month and year====
		while(true)
		{
			Select month=new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
			Select year=new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
			
			String cmon=month.getFirstSelectedOption().getText();
			String cyear=year.getFirstSelectedOption().getText();
			if(cmon.equals(Month) && cyear.equals(Year))
			{
				break;
			}
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"))).click();
		}
		List<WebElement> dateAuto=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
		
		for(WebElement dt:dateAuto)
		{
			if(dt.getText().equals(date)) 
			{
				dt.click(); 
				break;
			}
		}
		
	}

	
	//============Select item form the Ajax===============
	public void selectItem(String item)
	{
		dropdownHelper.selectLookupValue(itemName, item);
	}
	
	//==========Enter Qauntity============
	public void enterQty(String qty)
	{
		commonHelper.enterText(enterQty, qty);
	}
	
	//=============public void Enter List rate===================
	public void enterListRate(String rate)
	{
		commonHelper.enterText(listRate, rate);
	}
	
	//===========Select Business Term form the Ajax===========
	public void selectBusinessTer(String term)
	{
		dropdownHelper.selectLookupValue(businessterm, term);
	}
		
	//==========Enter Remarks field===============
	public void enterRemarks(String remark)
	{
		commonHelper.enterText(Remarks, remark);
	}
	
	//=============Save the Proforma invoice items=============
	public void saveInvoice()
	{
		commonHelper.click(save); 
	} 
	
	

	// Get Proforma Invoice Number

	public String getProformaNo() {
	    return Proformano.getAttribute("value");
	}

	// Get Date

	public String getDate() {
	    return date.getAttribute("value").trim();
	}

	// Get Tax Type

	public String getTaxType() {
	    return Taxtype.getAttribute("value").trim();
	}

	// Get Quotation Number

	public String getQuotationNo() 
	{
	    return quotation.getAttribute("value"); 
	}

	// Get Party Name

	public String getPartyName() {
	    return party.getAttribute("value");
	}

	// Get PO Number

	public String getPONo() {
	    return POno.getAttribute("value").trim();
	}

	// Get PO Date

	public String getPODate() {
	    return POdate.getAttribute("value");
	}

	// Get Item Name

	public String getItemName() {
	    return itemName.getAttribute("value");
	}

	// Get Quantity

	public String getQty() {
	    return enterQty.getAttribute("value").trim();
	}

	// Get List Rate

	public String getListRate() {
	    return listRate.getAttribute("value").trim(); 
	}

	// Get Business Term

	public String getBusinessTerm() {
	    return businessterm.getAttribute("value");
	}

	// Get Remarks

	public String getRemarks() {
	    return Remarks.getAttribute("value").trim();
	}
	
	public void waitForProformaInvoiceNo() {
        wait.until(ExpectedConditions.attributeToBeNotEmpty(
                Proformano, "value"));
    }

	
}
