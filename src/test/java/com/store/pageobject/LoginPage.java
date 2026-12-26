package com.store.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class LoginPage  {

	public WebDriver driver;
	public WebDriverWait wait;
	
	public By username=By.id("UserName");
	public By password=By.id("Password");
	public By lgnbtn=By.xpath("//button[normalize-space()='Log In']");
	
	
	public LoginPage(WebDriver driver, WebDriverWait wait) 
	{
		this.driver=driver;
		this.wait=wait;
	}
	public void EnterUsername(String name)
	{
		wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(name);
	}
	public void EnterPassword(String passwrd)
	{
		wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(passwrd);
	}
	public void Login()
	{
		wait.until(ExpectedConditions.elementToBeClickable(lgnbtn)).click();
	}
	public void FinalLogin(String user,String passw)
	{
		EnterUsername(user);
		EnterPassword(passw); 
		Login();  
	}
} 
