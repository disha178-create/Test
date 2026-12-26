package com.store.testcases;


import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.BeforeSuite;
//import org.testng.annotations.BeforeSuite;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Optional;
//import org.testng.annotations.Parameters;

import com.store.pageobject.LoginPage;

public class BaseClass 
{

    public static WebDriver driver;
    public static WebDriverWait wait;
    public Logger logger;
    public Properties p;
    
    String Loginurl = "https://printdemo.deverp.net/"; 
   
    @BeforeSuite
    //@BeforeTest
    //@Parameters({"os","browser"})
    public void setup() throws IOException 
    {
       logger=LogManager.getLogger(this.getClass()); 

       
       logger.info("**************Demo RMC opened succssesfully**************"); 
       

//       switch (br.toLowerCase()) {
//
//       case "chrome":
//           driver = new ChromeDriver();
//           break;
//
//       case "edge":
//           driver = new EdgeDriver();
//           break;
//
//       case "firefox":
//           driver = new FirefoxDriver();
//           break;
//
//       default:
//           //throw new IllegalArgumentException("Invalid Browser: " + br);
//    	   System.out.println("Invalid browser opened...");
//   }
       
       
       //Config properties and used for 
       FileReader f=new FileReader("D:\\Projects\\Stores\\Configuration\\config.properties");
       p=new Properties(); 
       p.load(f);
       
        
        driver = new ChromeDriver();  
        //driver = new FirefoxDriver();  
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 

        System.out.println("BaseClass driver: " + driver);  

        driver.get(p.getProperty("appURL"));  
        loginToApp();   
    }
 
    public void loginToApp()
    { 
        LoginPage login = new LoginPage(driver, wait);
        login.FinalLogin("Disha Valand", "7E843E");   
    } 
    
    public String captureScreen(String testName) throws IOException {
        if (driver == null) {
            return null; 
        }
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        File screenshotDir = new File(System.getProperty("user.dir") + File.separator + "screenshots");
        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
        }

        String targetFilePath = screenshotDir.getAbsolutePath() + File.separator + testName + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        FileUtils.copyFile(sourceFile, targetFile);  
        return targetFilePath;
    }
    
//    @AfterSuite
//    public void tearDown() 
//    {
//    	driver.quit();
//    }
}



