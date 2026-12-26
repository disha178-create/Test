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


public class DepartmentMaster {

	WebDriver driver;
	WebDriverWait wait;
	CommonHelper commonHelper;
	
	DropdownHelper dropdownHelper;
	SoftAssert soft;

	// =========== 2. Constructor============

	public DepartmentMaster(WebDriver driver, WebDriverWait wait) {

		this.driver = driver;
		this.wait = wait;

		PageFactory.initElements(driver, this);

		commonHelper = new CommonHelper(driver);
		dropdownHelper = new DropdownHelper(driver, 10);

		
		soft = new SoftAssert(); 
	}

	// ================== 1. Locators using Page Factory===============
	@FindBy(id = "btnNew")
	WebElement newbtn;

	@FindBy(id = "ifrmodal2")
	WebElement frame1;

	@FindBy(id = "txtdepartmentmasterdeptcode")
	WebElement deptCode;

	@FindBy(id = "txtdepartmentmasterbranchid")
	WebElement BranchName;

	@FindBy(id = "txtdepartmentmasterdeptname")
	WebElement DeptName;

	@FindBy(id = "txtdepartmentmasterparentdeptid")
	WebElement ParentId;

	@FindBy(id = "btndeptheadid")
	WebElement DeptHead;

	@FindBy(id = "txtdepartmentmasterremarks")
	WebElement Remarks;

	@FindBy(id = "txtdepartmentmasterstatus")
	WebElement Status;

	@FindBy(id = "btnSave")
	WebElement Save;

	// ======== Open Page URL===========

	public void openDepartmentPage() {

		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://shilp26.deverp.net/app/indexlist.html?DepartmentMaster");
		commonHelper.waitForElementClickable(newbtn);
	}

	// ============== Click on NEW button================

	public void openNewbtn() {
		commonHelper.click(newbtn);
		soft.assertTrue(newbtn.isDisplayed(), "Pass:New button is display");
	}

	// ================= Switch to iframe=================

	public void openFrame(String frame1) {
		commonHelper.switchToFrame(frame1);
	}

	// ===========Select Action ===============
	public void SelectBranchName(String branchnm) {
		dropdownHelper.selectByValue(BranchName, branchnm);
	}

	public void SelectParentDept(String parent) {
		dropdownHelper.selectByValue(ParentId, parent);
	}

	// ===========Enter Action ===============
	// ===========Button Action=============== select , enter , click

	public void deptcode(String code) {
		commonHelper.enterText(deptCode, code);
	}

	// =============Select branch name Dropdown=================

	// ===========Enter Department Name=============
	public void EnterDeptName(String deptnm) {
		commonHelper.enterText(DeptName, deptnm);
	}

	// ============Select parent department Dropdown===============

	// ==============Select Department Head Ajax===============
	public void DeptHeadAjax(String Depthead) {
		dropdownHelper.selectLookupValue(DeptHead, Depthead);
	}

	// =============Enter Remarks Field value===========
	public void EnterRemarks(String remarks) {
		commonHelper.enterText(Remarks, remarks);
	}

	// ===============Select Status from the dropdown===============
	public void SelectStatus(String status) {
		dropdownHelper.selectByValue(Status, status);
	}

}
