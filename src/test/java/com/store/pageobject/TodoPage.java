package com.store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TodoPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    public TodoPage(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	        PageFactory.initElements(driver, this);

	        System.out.println("TodoPage driver: " + this.driver);
	    }

    @FindBy(id = "btnNew")
    WebElement newBtn;

    public void openTodoPage() {
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("http://demormc.deverp.net/app/indexList.html?TodoWork");

        wait.until(ExpectedConditions.elementToBeClickable(newBtn));
    }

    public void clickNewButton() {
        wait.until(
            ExpectedConditions.elementToBeClickable(newBtn)
        ).click();
    }

    public void switchToFrame(String frameName) {
        wait.until(
            ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameName)
        );
    }
}


