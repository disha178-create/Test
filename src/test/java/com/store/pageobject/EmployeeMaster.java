package com.store.pageobject;

import java.io.File;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.store.utilities.CommonHelper;

import com.store.utilities.DropdownHelper;


public class EmployeeMaster {

	
		WebDriver driver;
		WebDriverWait wait;
		CommonHelper commonHelper;
		DropdownHelper dropdownHelper;
		SoftAssert soft;
		
	
		
		//=========== 1. Constructor============
	
	    public EmployeeMaster(WebDriver driver,WebDriverWait wait) {  
	
	        this.driver = driver;
	        this.wait = wait;
	 
	        PageFactory.initElements(driver, this);
	        
			commonHelper = new CommonHelper(driver);
			dropdownHelper = new DropdownHelper(driver , 10);
		
			soft = new SoftAssert(); 
			
	    }
	    
	    //================== 2. Locators using Page Factory===============
	    @FindBy(id = "btnNew")
	     WebElement newbtn;
	
	    @FindBy(id = "ifrmodal2")
	     WebElement frame1;
	    
	    @FindBy(id = "txtemployeemasterempid")
	    WebElement empid;
	    @FindBy(id = "txtemployeemasterempcode")
	    WebElement empcode;
	    @FindBy(id = "txtemployeemastertitle")
	    WebElement title;
	    @FindBy(id = "txtemployeemasterfirstname")
	    WebElement firstname;
	    @FindBy(id = "txtemployeemastermiddlename")
	    WebElement middlename;
	    @FindBy(id = "txtemployeemasterlastname")
	    WebElement lastname;
	    @FindBy(id = "txtemployeemastershortname")
	    WebElement shortname;
	    @FindBy(id = "txtemployeemastergender")
	    WebElement gender;
	    @FindBy(id = "txtemployeemasterdesignationid")
	    WebElement designationid;
	    @FindBy(id = "txtemployeemasterbranchid")
	    WebElement branchid;
	    @FindBy(id = "btndepartmentid")
	    WebElement departmentid;
	    @FindBy(id = "txtemployeemasteraddress")
	    WebElement address;
	    @FindBy(id = "btncity")
	    WebElement city;
	    @FindBy(id = "txtemployeemasterstate")
	    WebElement state;
	    @FindBy(id = "txtemployeemasterpin")
	    WebElement pin;
	    @FindBy(id = "txtemployeemastercountry")
	    WebElement country; 
	    @FindBy(id = "txtemployeemasteremailid")
	    WebElement emailid;
	    @FindBy(id = "txtemployeemasterpersonemailid")
	    WebElement personemailid;
	    @FindBy(id = "txtemployeemasterphoneno")
	    WebElement phoneno;
	    @FindBy(id = "txtemployeemastermobileno")
	    WebElement mobileno;
	    @FindBy(id = "txtemployeemasteraddress1")
	    WebElement address1;
	    @FindBy(id = "btncity1")
	    WebElement city1;
	    @FindBy(id = "txtemployeemasterstate1")
	    WebElement state1;
	    @FindBy(id = "txtemployeemasterpin1")
	    WebElement pin1;
	    @FindBy(id = "txtemployeemastercountry1")
	    WebElement country1;
	    @FindBy(id = "txtemployeemasterphoneno1")
	    WebElement phoneno1;
	    @FindBy(id = "txtemployeemasterremarks")
	    WebElement remarks;
	    @FindBy(id = "txtemployeemasterbirthdate")
	    WebElement birthdate;
	    @FindBy(id = "txtemployeemasterjoindate")
	    WebElement joindate;
	    @FindBy(id = "txtemployeemasterpf")
	    WebElement pf;
	    @FindBy(id = "txtemployeemasterpfno")
	    WebElement pfno;
	    @FindBy(id = "txtemployeemasterpfdate")
	    WebElement pfdate;
	    @FindBy(id = "txtemployeemasteresi")
	    WebElement esi;
	    @FindBy(id = "txtemployeemasteresino")
	    WebElement esino;
	    @FindBy(id = "txtemployeemasteresicenter")
	    WebElement esicenter;
	    @FindBy(id = "txtemployeemasterproftax") 
	    WebElement proftax;
	    @FindBy(id = "txtemployeemasterresigndate")
	    WebElement resigndate;
	    @FindBy(id = "txtemployeemasterresignreason")
	    WebElement resignreason;
	    @FindBy(id = "txtemployeemastersalarycodeid")
	    WebElement salarycodeid;
	    @FindBy(id = "txtemployeemasterbasicamount")
	    WebElement basicamount;
	    @FindBy(id = "txtemployeemasterctc")
	    WebElement ctc;
	    @FindBy(id = "txtemployeemasternomineename")
	    WebElement nomineename;
	    @FindBy(id = "txtemployeemasternomineerelation")
	    WebElement nomineerelation;
	    @FindBy(id = "txtemployeemasternomineeaddress")
	    WebElement nomineeaddress;
	    @FindBy(id = "txtemployeemasternomineeremarks")
	    WebElement nomineeremarks;
	    @FindBy(id = "txtemployeemasterstatus")
	    WebElement status;
	    @FindBy(id = "txtemployeemastercuid") 
	    WebElement cuid;
	    @FindBy(id = "txtemployeemastercdt")
	    WebElement cdt;
	    @FindBy(id = "txtemployeemastermuid") 
	    WebElement muid;
	    @FindBy(id = "txtemployeemastermdt")
	    WebElement mdt;
	    @FindBy(id = "txtemployeemastercardno")
	    WebElement cardno;
	    @FindBy(id = "txtemployeemasteremptype")
	    WebElement emptype;
	    @FindBy(id = "txtemployeemasterimage")
	    WebElement image;
	    @FindBy(id = "txtemployeemasterannivarsarydate")
	    WebElement annivarsarydate;
	    @FindBy(id = "txtemployeemasterbankname")
	    WebElement bankname;
	    @FindBy(id = "txtemployeemasterifsccode")
	    WebElement ifsccode;
	    @FindBy(id = "txtemployeemasteractype") 
	    WebElement actype;
	    @FindBy(id = "txtemployeemasteracno")
	    WebElement acno;
	    @FindBy(id = "txtemployeemasterpanno")
	    WebElement panno;
	    @FindBy(id = "txtemployeemasteradharno")
	    WebElement adharno;
	    @FindBy(id = "txtemployeemasteruserid")
	    WebElement userid;
	    @FindBy(id = "txtemployeemastercontractorname")
	    WebElement contractorname;
	    @FindBy(id = "txtemployeemasterworkingdetails")
	    WebElement workingdetails;
	    @FindBy(id = "btnreportingperson")
	    WebElement reportingperson;
	    @FindBy(id = "txtemployeemastereducation")
	    WebElement education;
	    @FindBy(id = "txtemployeemasterworkingexpert")
	    WebElement workingexpert;
	    @FindBy(id = "txtemployeemastermainstream")
	    WebElement mainstream;
	    @FindBy(id = "btnrefofexistemp")
	    WebElement refofexistemp;
	    @FindBy(id = "txtemployeemasterdescription")
	    WebElement description;
	    
	    
	    
	    
	    //======== Open Page URL===========
	    
	    public void openEmployeeeMasterPage() {
	    	
	    	driver.switchTo().newWindow(WindowType.TAB);
			driver.get("http://demormc.deverp.net/app/indexlist.html?EmployeeMaster");
			commonHelper.waitForElementClickable(newbtn);
			soft.assertTrue(frame1.isDisplayed(),
		            "Fail: Employee form iframe is not displayed"); 
		}  
	    
	    
	    // ============== Click on NEW button================

	    public boolean newbtn()
	    {
	    	return newbtn.isDisplayed();
	    }
	    
	    public void openNewbtn()
	    {
	    	//soft.assertTrue(newbtn.isDisplayed(), "Fail:New button is not display");
	    	commonHelper.click(newbtn);
//	    	System.out.println("Pass:New button is display");
//	    	
//	    	System.out.println("New button is click successfully...");
	    	
	    	
	    } 
 

	    // ================= Switch to iframe=================

	    public void openFrame(String frame1) 
	    {
	    	commonHelper.switchToFrame(frame1);
	    	try {
	            driver.switchTo().defaultContent();

	            WebElement frame = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                    By.id(frame1)
	                )
	            );

	            soft.assertTrue(
	                frame.isDisplayed(),
	                "FAIL: Employee form iframe is not displayed"
	            );

	            driver.switchTo().frame(frame);

	            System.out.println("PASS: Employee form iframe is displayed"); 

	        } catch (Exception e) {
	            soft.fail("FAIL: Unable to open Employee form iframe. "
	                    + e.getMessage());
	            throw new RuntimeException(e);
	        } 
	    }
	    
	    
	    public void verifyFieldValue(
	            WebElement element,
	            String expectedValue,
	            String fieldName) {

	        try {
	            String actualValue = element.getAttribute("value");

	            soft.assertEquals(
	                actualValue,
	                expectedValue,
	                "FAIL: " + fieldName + " value mismatch" 
	            );

	            if (expectedValue.equals(actualValue)) {
	                System.out.println("PASS: " + fieldName
	                        + " value verified: " + actualValue);
	            } else {
	                System.out.println("FAIL: " + fieldName
	                        + " expected = " + expectedValue
	                        + ", actual = " + actualValue);
	            } 

	        } catch (Exception e) { 
	            soft.fail("FAIL: Unable to verify " + fieldName
	                    + ". " + e.getMessage());  
	        }
	    }    

	    
	    
		  //=============Enter Text into textbox==================
	    public void enterTextMethod(
	    		String text,
	    		String titlevalue,
	    		String firstnamevalue,
	    		String middlenamevalue,
	    		String lastnamevalue,
	    		String mobilenovalue,
	    		String personemail,
	    		String address,
	    		String pincode,
	    		String state1,
	    		String Country,
	    		String nomname,
	    		String nomaddress,
	    		String nomremarks
	    		) 
	    {
	    	
	    	commonHelper.enterText(cardno, text); 
	    	verifyFieldValue(cardno, text,"Card No");
	    	commonHelper.enterText(title, titlevalue);
	    	verifyFieldValue(title, titlevalue,"Title Name");
	    	commonHelper.enterText(firstname, firstnamevalue); 
	    	commonHelper.enterText(middlename, middlenamevalue);
	    	commonHelper.enterText(lastname, lastnamevalue);
	    	commonHelper.enterText(mobileno, mobilenovalue);
	    	commonHelper.enterText(personemailid, personemail);
	    	commonHelper.enterText(address1, address);
	    	commonHelper.enterText(pin1, pincode); 
	    	commonHelper.enterText(state, state1); 
	    	commonHelper.enterText(country, Country);
	    	commonHelper.enterText(nomineename, nomname);
	    	commonHelper.enterText(nomineeaddress, nomaddress);
	    	commonHelper.enterText(nomineeremarks, nomremarks); 
	    	 
	    }     
	    
	    
	    
	    //===============Select Value from the Ajax===============
	    public void selectAjaxValue(
	    		String dept,
	    		String City,
	    		String City1

	    		)
	    
	    {
	    	dropdownHelper.selectLookupValue(departmentid, dept); 
	    	dropdownHelper.selectLookupValue(city, City); 
	    	dropdownHelper.selectLookupValue(city1, City1);
	    	
	    	
	    }  
	    
	    
	    
	    //============Select Value from the dropdown===============
	    public void selectDropdownValue(
	    		String branchnm,
	    		String desig,
	    		String gen,
	    		String nmrel,
	    		String status1
	    		)
	    {
	    	dropdownHelper.selectByValue(branchid, branchnm); 
	    	dropdownHelper.selectByValue(designationid, desig);
	    	dropdownHelper.selectByValue(gender, gen);
	    	dropdownHelper.selectByValue(nomineerelation, nmrel);
	    	dropdownHelper.selectByValue(status, status1);   
	    }
	    
	    
	
	    //select date automatically.
	    public void selectDate()  
	    {
	    	commonHelper.click(joindate); 
	    	String year="2026";
			String month="Nov";
			String date="14"; 
			 
			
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
			commonHelper.click(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"));
			
			}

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
	    
		public String getTitle()
		{
			 String actualTitle = driver.getTitle();
			 String expected = "Employee Master";

			 
			 if (expected.equals(actualTitle))
			 {
				    System.out.println("PASS: Page title name is matched...."+actualTitle);   
			 } 
			 else 
			 {
				    System.out.println("FAIL: Page title name is not matched....");
				    System.out.println("Expected Title: " + expected); 
				    System.out.println("Actual Title: " + actualTitle); 
			}
			return actualTitle; 
			
		}
		
		
		public void screenshot() 
	    {
	    	TakesScreenshot sc=(TakesScreenshot)driver;
	    	File f1=sc.getScreenshotAs(OutputType.FILE);
	    	File dr=new File("D:\\Projects\\Stores\\Screenshot\\emp.png");
	    	f1.renameTo(dr); 
	    }
 

}
