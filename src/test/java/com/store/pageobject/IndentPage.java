
package com.store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.store.utilities.CommonHelper;
import com.store.utilities.DropdownHelper;

public class IndentPage {

    WebDriver driver;
    WebDriverWait wait;

    CommonHelper commonHelper;
    DropdownHelper dropdownHelper;


    // Constructor

    public IndentPage(WebDriver driver, WebDriverWait wait) {

        this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this);

        commonHelper = new CommonHelper(driver);
        dropdownHelper = new DropdownHelper(driver, 10); 
    }


    // Locators

    @FindBy(id = "txtindenthdrindentid")
    WebElement indentid;

    @FindBy(id = "txtindenthdrindentno")
    WebElement indentno;

    @FindBy(id = "txtindenthdrdate")
    WebElement date;

    @FindBy(id = "txtindenthdrdeptid")
    WebElement deptid;

    @FindBy(id = "txtindenthdrtotalqty")
    WebElement totalqty;

    @FindBy(id = "txtindenthdrremarks")
    WebElement remarks;

    @FindBy(id = "btngodownid")
    WebElement godownid;

    @FindBy(id = "btnindentby")
    WebElement indentBy;

    @FindBy(id = "btnitemid0")
    WebElement itembtn;

    // Original Qty locator supplied by you.
    // Verify this ID in the Indent page HTML.
    @FindBy(id = "txtrequisitionitemqty0")
    WebElement qty;

    @FindBy(id = "btnSave")
    WebElement save;
    
    @FindBy(id = "btnAuth")
    WebElement auth;


    // Frame Switching


public void openIndentFrame() {

    // First switch to main page
    driver.switchTo().defaultContent();

    // Switch to First Frame
    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
            By.xpath("//iframe[@id='ifrmodal2']")));

    System.out.println("First frame switched");

    // Switch to Second Nested Frame
    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
            By.xpath("//iframe[@id='ifrmodal2']")));

    System.out.println("Second frame switched");
}


	//OPen Indent page:
	public void openIndent()
	{
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("demormc.deverp.net/App/index.html?IndentHdr");
	}

    // Wait for Indent Screen

    public void waitForIndentScreen() {
    	commonHelper.waitForElementClickable(date);
        wait.until(ExpectedConditions.elementToBeClickable(date));
    }


    // Get Value / Text

    private String getElementValue(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        String value = element.getAttribute("value");

        if (value != null && !value.trim().isEmpty()) {
            return value.trim();
        }

        return element.getText().trim();
    }
    


    // Get Indent Number

    public String getIndentNumber() {

        wait.until(d ->
                indentno.getAttribute("value") != null &&
                !indentno.getAttribute("value").trim().isEmpty());

        return indentno.getAttribute("value").trim();
    }


    // Get Indent Qty

    public String getIndentQty() {

        return getElementValue(qty);
    }


    // Get Header Total Qty

    public String getIndentTotalQty() {

        return getElementValue(totalqty);
    }


    // Get Item

    public String getIndentItem() {

        return getElementValue(itembtn);
    }


    // Get Godown

    public String getIndentGodown() {

        return getElementValue(godownid);
    }


    // Get Department

    public String getIndentDepartment() {

        return getElementValue(deptid);
    }


    // Remarks

    public void RemarksField(String txt) {

        commonHelper.enterText(remarks, txt); 
    }


    // Save Indent


	public void saveIndent() {
	
	    wait.until(ExpectedConditions.visibilityOf(save));
	
	    wait.until(ExpectedConditions.elementToBeClickable(save));
	
	    System.out.println("Save button displayed: " + save.isDisplayed());
	
	    System.out.println("Save button enabled: " + save.isEnabled());
	
	    try {
	
	        save.click();
	
	        System.out.println("Save button clicked successfully");
	
	    } catch (org.openqa.selenium.ElementClickInterceptedException e) {
	
	        System.out.println("Normal click intercepted. Trying JavaScript click.");
	
	        ((org.openqa.selenium.JavascriptExecutor) driver)
	                .executeScript("arguments[0].click();", save);
	    }
	} 
	
	
	//Auth indent button:
	public void clickAuth()
	{
		commonHelper.click(auth);
	}


}
