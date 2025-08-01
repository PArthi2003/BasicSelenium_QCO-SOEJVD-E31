package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingDropDownUsingKeysClassTest {

	@Test
	public void HandlingDropDownUsingKeysClassTest()  {
		
		//*UsingKeyBoardStrokes--->>KeysClass and RobotClass
	    //*Using SelectClass
		//*Using WebElement
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Create new account")).click();
		
		WebElement dateList = driver.findElement(By.id("day"));
		dateList.click();
		dateList.sendKeys(Keys.ARROW_DOWN);
		dateList.sendKeys(Keys.ARROW_DOWN);
		
		 WebElement monthList = driver.findElement(By.id("month"));
		 monthList.click();
		 monthList.sendKeys(Keys.ARROW_UP);
		 monthList.sendKeys(Keys.ARROW_UP);
		 monthList.sendKeys(Keys.ARROW_UP);
		 
		 WebElement yearList = driver.findElement(By.id("year"));
		 yearList.click();
		 yearList.sendKeys(Keys.ARROW_DOWN);
		 yearList.sendKeys(Keys.ARROW_DOWN);
		 yearList.sendKeys(Keys.ARROW_DOWN);
		 
		 
	}

}
