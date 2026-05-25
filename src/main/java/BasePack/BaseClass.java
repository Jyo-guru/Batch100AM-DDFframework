package BasePack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class BaseClass {
	public static WebDriver driver;
	public static Properties obj;
  @BeforeMethod
  public void OpenBrowser() throws IOException 
  {
	  
	  System.setProperty("webdriver.chrome.driver", "C:\\Users\\dell\\eclipse-workspace\\Batch10AM_OrangeHrm\\MyBrowser\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.manage().window().maximize();
	  FileInputStream f = new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\Batch10AM_OrangeHrm\\src\\data\\java\\DataPack\\InputData");
	  obj = new Properties();
	  obj.load(f);   //flat file loaded to properties
	 // String S = obj.getProperty("N");
	//  System.out.println(S);
	  
	 
	  
	  
	  }
 
  @AfterMethod
  public void CloseBrowser() 
  {
	  
	 //driver.quit();
	  System.out.println("TestCase excuted succesfully");
  }

}
