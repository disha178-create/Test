package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.store.pageobject.ItemMasterPrint;

public class TC_ItemMasterPrint extends BaseClass
{

	ItemMasterPrint item;

	@BeforeMethod
	public void setupPage()
	{
		item=new ItemMasterPrint(driver,wait);

	} 

	@Test

	public void AllItemMasterPrintAction()
	{

		item.openItemMasterPrintPage(); 
		item.clickNew();
		item.openframe("ifrmodal2");
		
	}  
}
