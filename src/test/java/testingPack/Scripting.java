package testingPack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Scripting extends ReusedMethods {

	public void LoginPage() throws IOException 
	  {
		  driver.get(obj.getProperty("url"));
		  xp("xun").sendKeys(obj.getProperty("UN"));
		  xp("xpwd").sendKeys(obj.getProperty("PWD"));
		  xp("xsub").click();
		  //ss("After_Login");
		  
		  
	  }
	//add one employee
	public void oneemployee() throws InterruptedException, AWTException
	{
		time(2);
		Actions A = new Actions(driver);
		A.moveToElement(xp("xpim")).perform();
		time(1);
		xp("xae").click();
		time(1);
		driver.switchTo().frame(xp("xframe"));
		time(1);
		xp("xcode").clear();
		time(1);
		xp("xcode").sendKeys("5355");
		time(1);
		xp("xln").sendKeys("Ice");
		time(1);
		xp("xfn").sendKeys("Cream");
		time(1);
		xp("xmn").sendKeys("Banana");
		time(1);
		xp("xnn").sendKeys("Chips");
		time(1);
		A.moveToElement(xp("xcf")).click().perform();
		time(1);
		StringSelection SS = new StringSelection("C:\\Users\\dell\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-05-08 190548.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS,null);
		time(1);
		Robot R = new Robot();
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		time(1);
		R.keyPress(KeyEvent.VK_ENTER);
		R.keyRelease(KeyEvent.VK_ENTER);
		
		time(2);
		xp("xsave").click();
		time(2);
		xp("xback").click();
	}
		
		//add oneexcel employee
		public void oneexcel() throws IOException, InterruptedException, AWTException
		{
			 FileInputStream fis = new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\Batch10AM_OrangeHrm\\src\\data\\java\\DataPack\\OrangeHrm.xlsx");
			XSSFWorkbook wb =  new XSSFWorkbook(fis);
			XSSFSheet sht = wb.getSheet("Employee Data");
			int eid = (int)sht.getRow(1).getCell(0).getNumericCellValue();
			String eln = sht.getRow(1).getCell(1).getStringCellValue();
			String efn = sht.getRow(1).getCell(2).getStringCellValue();
			String emn = sht.getRow(1).getCell(3).getStringCellValue();
			String enn = sht.getRow(1).getCell(4).getStringCellValue();
			time(2);
			Actions A = new Actions(driver);
			A.moveToElement(xp("xpim")).perform();
			time(1);
			xp("xae").click();
			time(1);
			driver.switchTo().frame(xp("xframe"));
			time(1);
			xp("xcode").clear();
			time(1);
			xp("xcode").sendKeys(String.valueOf(eid));
			time(1);
			xp("xln").sendKeys(eln);
			time(1);
			xp("xfn").sendKeys(efn);
			time(1);
			xp("xmn").sendKeys(emn);
			time(1);
			xp("xnn").sendKeys(enn);
			time(1);
			A.moveToElement(xp("xcf")).click().perform();
			time(1);
			StringSelection SS = new StringSelection("C:\\Users\\dell\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-05-08 190548.png");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS,null);
			time(1);
			Robot R = new Robot();
			R.keyPress(KeyEvent.VK_CONTROL);
			R.keyPress(KeyEvent.VK_V);
			R.keyRelease(KeyEvent.VK_CONTROL);
			R.keyRelease(KeyEvent.VK_V);
			time(1);
			R.keyPress(KeyEvent.VK_ENTER);
			R.keyRelease(KeyEvent.VK_ENTER);
			
			time(2);
			xp("xsave").click();
			time(2);
			xp("xback").click();
		}
		
		
		
		//add multiple employees employee
				public void addmulemps() throws IOException, InterruptedException, AWTException
				{
					 FileInputStream fis = new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\Batch10AM_OrangeHrm\\src\\data\\java\\DataPack\\OrangeHrm.xlsx");
					XSSFWorkbook wb =  new XSSFWorkbook(fis);
					XSSFSheet sht = wb.getSheet("Employee Data");
					
					//for(int i =1;i<=sht.getLastRowNum();i++)
					for(int i =1;i<=sht.getLastRowNum();i++)
					{					
					int eid = (int)sht.getRow(i).getCell(0).getNumericCellValue();
					String eln = sht.getRow(i).getCell(1).getStringCellValue();
					String efn = sht.getRow(i).getCell(2).getStringCellValue();
					String emn = sht.getRow(i).getCell(3).getStringCellValue();
					String enn = sht.getRow(i).getCell(4).getStringCellValue();
					time(2);
					Actions A = new Actions(driver);
					A.moveToElement(xp("xpim")).perform();
					time(1);
					xp("xae").click();
					time(1);
					driver.switchTo().frame(xp("xframe"));
					time(1);
					xp("xcode").clear();
					time(1);
					xp("xcode").sendKeys(String.valueOf(eid));
					time(1);
					xp("xln").sendKeys(eln);
					time(1);
					xp("xfn").sendKeys(efn);
					time(1);
					xp("xmn").sendKeys(emn);
					time(1);
					xp("xnn").sendKeys(enn);
					time(1);
					A.moveToElement(xp("xcf")).click().perform();
					time(1);
					StringSelection SS = new StringSelection("C:\\Users\\dell\\eclipse-workspace\\Batch10AM_OrangeHrm\\Images\\"+efn + ".jfif");
					Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS,null);
					time(1);
					Robot R = new Robot();
					R.keyPress(KeyEvent.VK_CONTROL);
					R.keyPress(KeyEvent.VK_V);
					R.keyRelease(KeyEvent.VK_CONTROL);
					R.keyRelease(KeyEvent.VK_V);
					time(1);
					R.keyPress(KeyEvent.VK_ENTER);
					R.keyRelease(KeyEvent.VK_ENTER);
					
					time(2);
					//ss(efn+".Before_Save");
					xp("xsave").click();
					time(2);
					//ss(efn+".After_Save");

					xp("xback").click();
					driver.switchTo().defaultContent();
					time(2);
					//ss(efn+".After_Add");
					System.out.println("-------Employee with name "+ efn + "addeed successfully");
					}
					
					
					
					
				}
				
				//edit multi employees employee
				public void editone() throws IOException, InterruptedException, AWTException
				{
					 FileInputStream fis = new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\Batch10AM_OrangeHrm\\src\\data\\java\\DataPack\\OrangeHrm.xlsx");
					XSSFWorkbook wb =  new XSSFWorkbook(fis);
					XSSFSheet sht = wb.getSheet("Employee Data");
					
					String eln = sht.getRow(1).getCell(1).getStringCellValue();
					time(2);
					driver.switchTo().frame(xp("xframe"));
					time(2);
					driver.findElement(By.partialLinkText("Suriya")).click();
					time(2);
					xp("xedit").click();
					time(3);
					xp("xeln").clear();
					time(3);
					xp("xeln").sendKeys(obj.getProperty("C"));
					time(2);
					xp("xsave2").click();
					time(2);
					xp("xback").click();	
				}
				
				//edit multiple employees employee
				public void editmultiple() throws IOException, InterruptedException, AWTException
				{
					 FileInputStream fis = new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\Batch10AM_OrangeHrm\\src\\data\\java\\DataPack\\OrangeHrm.xlsx");
					XSSFWorkbook wb =  new XSSFWorkbook(fis);
					XSSFSheet sht = wb.getSheet("Employee Data");
					for(int i = 1;i<=sht.getLastRowNum();i++)
					{
					
					String eln = sht.getRow(i).getCell(1).getStringCellValue();
					String enn = sht.getRow(i).getCell(5).getStringCellValue();
					//time(2);
					
					driver.switchTo().frame(xp("xframe"));
					//time(2);
					driver.findElement(By.partialLinkText(eln)).click();
	
					//time(2);
					//xp("xedit").click();
					((JavascriptExecutor)driver).executeScript("arguments[0].click()",xp("xedit"));
					
					//time(3);
					xp("xeln").clear();
					//time(3);
					xp("xeln").sendKeys(enn);
					//time(2);
					xp("xsave2").click();
					//time(2);
					xp("xback").click();
					//time(4);
					
					driver.switchTo().defaultContent();
					//time(3);
				}
				
				}
					//delete one employees employee
					public void deleteone() throws InterruptedException 
					{
						

						driver.switchTo().frame(xp("xframe"));

						time(2);
								xp("xtilak").click();
								
						time(2);
						xp("xdelete").click();
						time(3);
						
					}
					
					//delete multi employees employee
					public void deletemulti() throws InterruptedException 
					{
						

						driver.switchTo().frame(xp("xframe"));
                       
						time(2);
						
								xp("xall").click();
								
						time(2);
						xp("xdelete").click();
						time(3);
						
					}
					
		
		
		
		
		
		
				
		
	
}
