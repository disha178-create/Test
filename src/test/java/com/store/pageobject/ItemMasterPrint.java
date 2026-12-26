package com.store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;

public class ItemMasterPrint {

		WebDriver driver;
		WebDriverWait wait;
		CommonHelper commonHelper;
		DropdownHelper dropdownHelper;
		
		
		//=======Constuctor============
		public ItemMasterPrint(WebDriver driver,WebDriverWait wait)
		{
			this.driver=driver;
			this.wait=wait;
			
			PageFactory.initElements(driver, this);
			commonHelper = new CommonHelper(driver);
			dropdownHelper = new DropdownHelper(driver , 10); 
		} 
		
		//===========Locators============
		@FindBy(id="btnNew")
		WebElement NewBtn;
		
		@FindBy(id="ifrmodal2")
		WebElement Iframe;
		
		@FindBy(id="txtitemmasterpartcode")
		WebElement Partcode;
		
		@FindBy(id="txtitemmastershortname")
		WebElement Shortname;
		
		@FindBy(id="txtitemmastergstsuptype")
		WebElement GSTType;
		
		@FindBy(id="txtitemmasteritemname")
		WebElement Itemname;
		
		@FindBy(id="btnuomid")
		WebElement UOM;
		
		@FindBy(id="btnhsncode")
		WebElement HSNCode;
		
		@FindBy(id="txtitemmasterforstock")
		WebElement Forstk;
		
		@FindBy(id="btnitemcategoryid")
		WebElement Itemcat;
		
		@FindBy(id="btnitemgroupid")
		WebElement Itemgrp;
		
		@FindBy(id="btnitemcompanyid")
		WebElement Itemcam;
		
		@FindBy(id="btnledgerid")
		WebElement Ledger;
		
		@FindBy(id="txtitemmastersrnoreq")
		WebElement BarcodeReq;
		
		@FindBy(id="txtitemmasterbatchreq")
		WebElement Batch;
		
		@FindBy(id="txtitemmasterautogen")
		WebElement Autogen;
		
		@FindBy(id="txtitemmasterprefix")
		WebElement Prefix;
		
		@FindBy(id="btnqctypeid")
		WebElement QCType;
		
		@FindBy(id="txtitemmasterremarks")
		WebElement Remarks;
		
		@FindBy(id="txtitemmasterdescription")
		WebElement Description;
		
		@FindBy(id="txtitemmasterstatus")
		WebElement Status;
		
		
		//=================Perform the Actions===============
		
		public void openItemMasterPrintPage()
		{
			driver.switchTo().newWindow(WindowType.TAB);
			driver.get("http://gravures.deverp.net/app/indexlist.html?itemmaster");
			commonHelper.waitForElementClickable(NewBtn);
		}
		
		//=====Click on new button==========
		public void clickNew()
		{
			commonHelper.click(NewBtn);
		}
		
		
		//===========switch to iframe=============
		public void openframe(String frame1)
		{
			commonHelper.switchToFrame(frame1);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}
