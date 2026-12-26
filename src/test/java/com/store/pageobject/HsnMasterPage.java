
package com.store.pageobject;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;


public class HsnMasterPage {

		WebDriver driver;
		WebDriverWait wait;
		CommonHelper commonHelper;
		DropdownHelper dropdownHelper;
		SoftAssert soft;
		
		
		
		// ===================Constructor=================== 
		public HsnMasterPage(WebDriver driver, WebDriverWait wait)
		{
			this.driver = driver; 
			this.wait = wait;
		
			PageFactory.initElements(driver, this);
		
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
			commonHelper = new CommonHelper(driver);
			dropdownHelper = new DropdownHelper(driver, 10);
			
			soft = new SoftAssert();  
			
		}
				


		// =================Locators ===============
		 @FindBy(id = "btnNew")
		 WebElement newbtn;
		
		 @FindBy(id = "ifrmodal2")
		 WebElement frame1;
	
		 @FindBy(xpath = "//div[@id='devToolBar']//button[@id='btnSave']")
		 WebElement savebtn;
	
		 @FindBy(xpath="//b[normalize-space()='X']")
		 WebElement closeBrowser;
		 
		 @FindBy(id = "txthsncodemsthsncode")
		 WebElement HSNCode;
		 
		 @FindBy(id = "txthsncodemsttaxtype")
		 WebElement TaxType;
		 
		 @FindBy(id = "txthsncodemsthsnname")
		 WebElement HSNName;
		 
		 @FindBy(id = "txthsncodemstdescription")
		 WebElement Desc;
		 
		 @FindBy(id = "txthsncodemststatus")
		 WebElement Status;
	 

	
		
		// ========================== Action method =================
	
		//Open the Page URL
		public void openHsnPage() {
			driver.switchTo().newWindow(WindowType.TAB);
			driver.get("http://demormc.deverp.net/app/indexlist.html?HSNCodeMst");
			commonHelper.waitForElementClickable(newbtn);
			driver.getTitle();
		}
	
		
		
				
		
		
		//==========Click on New button================
		public void openNewbtn()
		{
			commonHelper.click(newbtn);
		}
		

	   
	   // ============= Switch to iframe==============
		public void openFrame(String frame1) 
		{
			commonHelper.switchToFrame(frame1);
		}
	   
		

	    //============ Enter HSN Code==================
	    public void EnterHSNCode(String code)
	    {
	    	commonHelper.enterText(HSNCode, code); 
	    	getHSNCode(HSNCode, "1234", code);
	    	
	    } 
	    
//	    public void gethsncode(String code)
//	    {
//	    	getHSNCode(HSNCode, "1234", code);
//	    }
//	    
	
	    
	     
	    //==========Select Tax type from the ajax:================
	    public void SelectTaxType(String tax)
	    {
	    	
	    	dropdownHelper.selectByValue(TaxType, tax); 
	    } 
	    
	    
	    //===========Enter HSN Name:===============
	    public void EnterHSNName(String name)
	    {
	    	commonHelper.enterText(HSNName, name);
	    } 
	    
	    
	    //===========Enter Description===========
	    public void EnterDescription(String Descr)
	    { 
	    	commonHelper.enterText(Desc, Descr);
	    }
	    
	     
	    //============Select Status from the ajax:================
	    public void SelectStatus(String status)
	    {
	    	
	    	dropdownHelper.selectByValue(Status, status);
	    } 
	    
	  
	    
	    public void assertall()
	    {
	    	soft.assertAll();
	    }
	    
	    public void screenshots()
	    {
			TakesScreenshot sc1=(TakesScreenshot)driver;
			File f1=sc1.getScreenshotAs(OutputType.FILE);
			File d=new File("D:\\Projects\\Stores\\Screenshot\\1.png");
			f1.renameTo(d);
	    }
	    
	    
	    
	    //=============Assertions===========
	    
	    //Get the page title:
	    public String getTitle()
		{
			 String actualTitle = driver.getTitle();
			 String expected = "HSN Code Master";

			 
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
		
	    
	    
	    
	    
	    //Verify new button is display or not:
	    public boolean displaynewbtn()
		{
			boolean re= newbtn.isDisplayed();
			if(re)
			{
				System.out.println("New button is display");
			}
			else
			{
				System.out.println("New button is display"); 
			}
			return re;
		} 
	    
	    
	    
	    //Equals HSN code:
	    public void getHSNCode(
	    		WebElement element,
	    		String expec,
	    		String fieldname
	    		)
	    {
	    	String actual= element.getAttribute("value");
	    	soft.assertEquals(actual, expec, "FAIL: " + fieldname + " value mismatch"); 
	        
	    	if(expec.equals(actual))
	    	{
	    		System.out.println("Pass: "+fieldname+  " Value verified "+actual);
	    	}
	    	else
	    	{
	    		System.out.println("FAIL: " + fieldname
                        + " expected = " + expec
                        + ", actual = " + actual);  
	    	}
	    	
	    }
	    
	    
	    
    
}
