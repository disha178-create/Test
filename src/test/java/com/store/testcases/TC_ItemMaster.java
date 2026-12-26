package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.store.pageobject.ItemMaster;


public class TC_ItemMaster extends BaseClass{
	
	
	ItemMaster item;
		  
	
		@BeforeMethod
		public void setupPage()
		{
			item = new ItemMaster(driver,wait);
		}
	
		@Test  
		public void ItemMasterAllActions()  
		{  
			item.openItemMasterPage();
			
			item.openNewbtn();
			item.openFrame("ifrmodal2");
			item.EnterItemName("Test Item1");
			item.UOMAjax("4");
			item.selectItemType("Filler");
			item.SelectCat("Aggregate");
			item.SelectGroup("OTHER");
			item.SelectTaxType("28");
			item.EnterHSNCode("12345");
			item.SelectLedger("Aarya Enterprise");
			item.StockCheck(); 
			item.SelectStatus("D");
			//item.ClickSavebtn(); 
			item.AssertALL();    
		}  

}
