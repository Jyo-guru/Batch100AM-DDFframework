package testingPack;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class ReusedMethods extends ExecuteTestcases {
public WebElement xp(String K)
{
	return driver.findElement(By.xpath(obj.getProperty(K)));
	 
}
public void time(int r) throws InterruptedException
{
	int h = r*1000;
	Thread.sleep(h);

}
public void ss(String name) throws IOException
{
	File F= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	File T = new File("C:\\Users\\dell\\eclipse-workspace\\Batch10AM_OrangeHrm\\Screenshots\\" +name +".jpg");
	FileHandler.copy(F,T);
	
}
}
