package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.store.pageobject.DepartmentMaster;


public class TC_DepartmentMaster extends BaseClass {
	
	DepartmentMaster dept;
	  
	
	@BeforeMethod
	public void setupPage()
	{
		dept = new DepartmentMaster(driver,wait); 
	} 

	@Test  
	public void DepartmentMasterAllActions() 
	{
		dept.openDepartmentPage();
		dept.openNewbtn();
		dept.openFrame("ifrmodal2"); 
		dept.deptcode("12345");
		dept.SelectBranchName("1");
		dept.EnterDeptName("Test Department Master");
		//dept.SelectParentDept("100000003");
		dept.DeptHeadAjax("Admin");
		dept.EnterRemarks("This is Remarks field"); 
		dept.SelectStatus("D"); 
		
		
	} 
}
