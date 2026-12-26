package com.store.utilities;


import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropdownHelper {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public DropdownHelper(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(timeoutSeconds)
        );
    } 

    public void selectLookupValue(WebElement button, String value) {

        WebElement btn = wait.until(
            ExpectedConditions.elementToBeClickable(button)
        );
        btn.click();
 
        By option = By.xpath( 
            "//table[@id='gvSelectList']//tr[td[normalize-space()="
            + xpathLiteral(value.trim()) + "]]" 
        );

        try {
            WebElement row = wait.until(
                ExpectedConditions.elementToBeClickable(option)
            );
            row.click();

            System.out.println("Selected: " + value);

        } catch (org.openqa.selenium.TimeoutException e) {
            throw new RuntimeException(
                "Dropdown value not found or not clickable: " + value, e 
            );
        }
    }

    private String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'"; 
        }

        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        
        String[] parts = value.split("'", -1);
        return "concat('" + String.join("', \"'\", '", parts) + "')";
    } 
    
    // Use for normal select
    public void selectByValue(WebElement dropdown, String value) {
		wait.until(ExpectedConditions.visibilityOf(dropdown));

		Select select = new Select(dropdown);
		select.selectByValue(value); 
	}
    
    
    
}