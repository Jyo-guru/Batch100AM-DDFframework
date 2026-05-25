package testingPack;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BasePack.BaseClass;

public class ExecuteTestcases extends BaseClass {
	 @Test
	 public void Mytestcases() throws IOException, InterruptedException, AWTException 
	 {
		 Scripting S = new Scripting();
		 S.LoginPage();
		 //S.oneemployee();
		 //S.oneexcel();
		 //S.addmulemps();
		 //S.editone();
		 S.editmultiple();
		 //S.deleteone();
		 //S.deletemulti();
	  }

}
