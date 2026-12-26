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


public class ItemMaster {
	
		WebDriver driver;
		WebDriverWait wait;
		CommonHelper commonHelper;
		
		DropdownHelper dropdownHelper;
		SoftAssert soft;
	
		
		//=========== 2. Constructor============

	    public ItemMaster(WebDriver driver,WebDriverWait wait) {

	        this.driver = driver;
	        this.wait = wait;

	        PageFactory.initElements(driver, this);
	        
			commonHelper = new CommonHelper(driver);
			dropdownHelper = new DropdownHelper(driver , 10);
			
			 
			soft = new SoftAssert();
	    }
	    
	    //================== 1. Locators using Page Factory===============
	    @FindBy(id = "btnNew")
	     WebElement newbtn;

	    @FindBy(id = "ifrmodal2")
	     WebElement frame1;
	    
	    @FindBy(id = "txtitemmasteritemname")
	     WebElement ItemName;
	    
	    @FindBy(id = "txtitemmasteruomid")
	     WebElement UOM;
	    
	    @FindBy(xpath = "//a[@id='btnitemtypeid']")
	     WebElement Typedrp;
	    
	    @FindBy(xpath = "//td[normalize-space()='Cement']")
	     WebElement TypedrpValue;
	    
	    @FindBy(id="btnitemcategoryid")
	    WebElement ItemCat;
	    
	    @FindBy(id="btnitemgroupid")
	    WebElement ItemGrp;
	    
	    @FindBy(id = "txtitemmastertaxtype")
	    WebElement TaxType;
	    
	    @FindBy(id="txtitemmasterhsncode")
	    WebElement HSNCode;
	    
	    @FindBy(id="txtitemmasternonstock")
	    WebElement stock;
	    
	    @FindBy(id="txtitemmasterstatus")
	    WebElement Status;
	     
	    @FindBy(id="btnitemtypeid")
	    WebElement itemtype;
	    
	    @FindBy(id="btnSave")
	    WebElement Savebtn;
	    
	    @FindBy(id="btnledgerid")
	    WebElement Ledger;
	    
	    
	  //======== Open Page URL===========
	    
	    public void openItemMasterPage() {
	    	
	    	driver.switchTo().newWindow(WindowType.TAB);
			driver.get("http://demormc.deverp.net/app/indexlist.html?ItemMaster");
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

	    
	    //==========Enter Item Name===========
	    public void EnterItemName(String name)
	    {
	    	commonHelper.enterText(ItemName, name);
	    }
	    
	    //==========Select UOM from the ajax;
	    public void UOMAjax(String uom)
	    {
	    	dropdownHelper.selectByValue(UOM, uom); 
	    }
	    
	   	    
	  //===========Select Item Type Ajax=================
	    public void selectItemType(String typename) {
	    	dropdownHelper.selectLookupValue(itemtype, typename);
	    }
	    
	    
	  //===========Select Item Category Ajax=================
	    public void SelectCat(String catName)
	    {
	    	dropdownHelper.selectLookupValue(ItemCat, catName);
	    }
	    
	    
	    //===========Select Item Group Ajax=================
	    public void SelectGroup(String grp)
	    {
	    	dropdownHelper.selectLookupValue(ItemGrp, grp);
	    }
	    

	    
	    
	    //========== Select Tax type from the ajax:================
	    public void SelectTaxType(String tax)
	    {
	    	dropdownHelper.selectByValue(TaxType, tax);
	    }
	    
	    //=============== Enter HSN Code ==================
	    public void EnterHSNCode(String code)
	    {
	    	commonHelper.enterText(HSNCode, code);
	    }
	    
	    
	    //================Select Ledger name from the Ajax==================
	    public void SelectLedger(String ledger)
	    {
	    	dropdownHelper.selectLookupValue(Ledger, ledger);
	    }
	    
	    
	    //============Click on For stock checkbox===========
	    public void StockCheck()
	    {
	    	commonHelper.click(stock);
	    }
	    
	    
	    //============Select Status from the Dropdown:================
	    public void SelectStatus(String status)
	    {
	    	dropdownHelper.selectByValue(Status, status);
	    }
	    
	    //=============Click on save Button==================
	    public void ClickSavebtn()
	    {
	    	commonHelper.click(Savebtn);  
	    }
	    
	    
	    //==============Assertions Methods:===============
	    public void AssertALL()
	    {
	    	soft.assertAll();
	    }

	    
}
