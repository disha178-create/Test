package com.store.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.WebDriverWait;

import com.store.pageobject.ItemGroupMaster;

public class TC_ItemGroup extends BaseClass {

    @DataProvider(name = "itemGroupData")
    Object[][] getItemGroupData()
    {
         Object data[][]= {
            {"IG001", "Raw Material", "structures of iron or steel", "Test remarks1", "A"},
            {"IG002", "Finished Goods", "MACHINERY", "Test remarks2", "D"},
            {"IG003", "Packing Material", "Services", "Test remarks3", "D"}
        };
        return data;  
    }

    
    @Test(dataProvider = "itemGroupData")
    public void createItemGroup(
            String code,
            String name,
            String parentGroup,
            String remarks,
            String status)
    { 
        ItemGroupMaster itemGroup = 
                new ItemGroupMaster(driver, wait);

        itemGroup.openItemGroupMasterPage();
        itemGroup.openNewbtn();
        itemGroup.openFrame("ifrmodal2");

        itemGroup.Grpcode(code);
        itemGroup.EnterItemName(name);

        if (!parentGroup.isEmpty())
        {
            itemGroup.ParentGrpAjax(parentGroup);
        }

        itemGroup.EnterRemarks(remarks);
        itemGroup.SelectStatus(status);
     
    } 
} 





