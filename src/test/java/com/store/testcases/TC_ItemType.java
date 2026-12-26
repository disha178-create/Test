package com.store.testcases;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.store.pageobject.ItemTypeMaster;

public class TC_ItemType extends BaseClass {


	
	@DataProvider(name="Type")
	Object[][] getItemTypeData()
	{
		Object data[][]= {
				{"IT-1","Test Item Type1","This is Remarks field1.","D"},
				{"IT-2","Test Item Type2","This is Remarks field2.","D"},
				{"IT-3","Test Item Type3","This is Remarks field3.","D"},
				{"IT-4","Test Item Type4","This is Remarks field4.","D"},
				{"IT-5","Test Item Type5","This is Remarks field5.","D"}
		};
		return data; 
	}
	
	
	@Test//(dataProvider="Type")  
	public void ItemTypeAllActions() 
	{  
		ItemTypeMaster item = new ItemTypeMaster(driver,wait);
		item.openItemTypeMasterPage();
		item.openNewbtn();
		item.openFrame("ifrmodal2");
		item.Grpcode("IT-1");
		item.EnterItemName("Test Item Type1");
		item.EnterRemarks("This is Remarks field5.");
		item.SelectStatus("D"); 
	}
	
	
	
	

} 


