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
import org.testng.asserts.SoftAssert;

import com.store.utilities.CommonHelper;

import com.store.utilities.DropdownHelper;


public class EmployeeMaster_New {

	
		WebDriver driver;
		WebDriverWait wait;
		CommonHelper commonHelper;
		DropdownHelper dropdownHelper;
		SoftAssert soft;
		
	
		
		//=========== 1. Constructor============
	
	    public EmployeeMaster_New(WebDriver driver,WebDriverWait wait) {  
	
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
			driver.get("https://nakshatra.deverp.net/app/indexlist.html?EmployeeMaster");
			commonHelper.waitForElementClickable(newbtn);
			soft.assertTrue(frame1.isDisplayed(),
		            "Fail: Employee form iframe is not displayed");
		}  
	    
	    
	    // ============== Click on NEW button================
	    
	    public void openNewbtn()
	    {
	    	commonHelper.click(newbtn);
	    } 
	    
	    
	    
	    //Open frame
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
	    
	    
	    //Enter Card Number:
	    public void EnterCardNumber(String card)
	    {
	    	commonHelper.enterText(cardno, card);
	    }
	    
	    
	    //Select Branch name from the dropdown:
	    public void branchDropdown(String branchnm)
	    {
	    	dropdownHelper.selectByValue(branchid, branchnm);
	    }
	    

	    //Select Departent from the Ajax:
	    public void departmentAjax(String dept)
	    {
	    	dropdownHelper.selectLookupValue(departmentid, dept); 
	    }
	    
	    
	    //Select Designation from the dropdown:
	    public void designationAjax(String desig)
	    {
	    	dropdownHelper.selectByValue(designationid, desig);
	    } 
	    
	    
	    
	    
	    //Enter Employee name:
	    public void enterEmpName(String name)
	    {
	    	commonHelper.enterText(firstname, name);
	    }
	    
	    
	    //Enter Employee Middlename
	    public void enterMiddlename(String name)
	    {
	    	commonHelper.enterText(middlename, name);
	    }
	    
	    //Enter Employee Lastname
	    public void enterLastname(String name)
	    {
	    	commonHelper.enterText(lastname, name);
	    }
	    
	    
	    //Select Gender from the dropdown:
	    public void genderDropdown(String gen)
	    {
	    	dropdownHelper.selectByValue(gender, gen); 
	    }
	    
	    
	    //Enter Employee Mobile no:
	    public void enterMobileNo(String no)
	    {
	    	commonHelper.enterText(mobileno, no); 
	    }
	    
	    
	    //Enter Person email
	    public void personEmail(String email)
	    {
	    	commonHelper.enterText(personemailid, email);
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
	    
	    
	    
	    
	    //Enter Employee Address
	    public void enterAddress(String add)
	    {
	    	commonHelper.enterText(address1, add);
	    } 
	    
	    
	    //Enter Employee pincode
	    public void enterPinCode(String pin)
	    {
	    	commonHelper.enterText(pin1, pin);
	    }
	    
	    
	    //Select City from the Ajax:
	    public void cityAjax(String City)
	    {
	    	dropdownHelper.selectLookupValue(city, City);
	    }
	    
	    
	    //Enter employee state
	    public void enterState(String state1)
	    {
	    	commonHelper.enterText(state, state1);
	    } 
	    
	    
	    //Enter Employee country
	    public void enterCountry(String Country)
	    {
	    	commonHelper.enterText(country, Country);
	    }
	    
	    
	    //Select City from the ajax:
	    public void city1Ajax(String City1)
	    {
	    	dropdownHelper.selectLookupValue(city1, City1);
	    }
	    
	    
	    //Select Nominee relatuion from the dropdown:
	    public void nomineeDropdown(String nmrel)
	    {
	    	dropdownHelper.selectByValue(nomineerelation, nmrel);
	    }
	    
	    
	    //Select status from the dropdown:
	    public void statusDropdown(String status1)
	    {
	    	dropdownHelper.selectByValue(status, status1);  
	    }
	    
	    
	    
	    
	    //Perform Assertion:
	    
	    public boolean newbtn()
	    {
	    	return newbtn.isDisplayed();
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
	    
	    
  
	    public String getCardNo()
	    {
	    	return cardno.getAttribute("value");
	    }
	    
	    
	    public String getEmpname()
	    {
	    	return firstname.getAttribute("value");
	    }
   
	    
	    public String empMobileNo()
	    {
	    	return mobileno.getAttribute("value");
	    }
	    
	    public void getEmpNo()
	    {
	    	emptype.getAttribute("value");
	    }
	    
	  
  
}	    

	    
	    