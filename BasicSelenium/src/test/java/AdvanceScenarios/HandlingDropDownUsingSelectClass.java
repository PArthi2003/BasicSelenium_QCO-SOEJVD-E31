package AdvanceScenarios;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropDownUsingSelectClass {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		driver.manage().window().maximize();
		
        driver.findElement(By.linkText("Create new account")).click();
		
		//WebElement dateList = driver.findElement(By.id("day"));
		//Select select1 = new Select(dateList);
		//select1.selectByIndex(9);
		
		//WebElement monthList = driver.findElement(By.id("month"));
		//Select select2 = new Select(monthList);
		//select2.selectByIndex(9);
        
        //WebElement yearList = driver.findElement(By.id("year"));
        //Select select3 = new Select(yearList);
        //select3.selectByIndex(5);
        
        //---------------------------------------------------------------------------------------------------
        
        //select by Index------>>index value starts from 0
        
        //WebElement dateList = driver.findElement(By.id("day"));
		//Select select1 = new Select(dateList);
		//select1.selectByIndex(24);
		
		//WebElement monthList = driver.findElement(By.id("month"));
		//Select select2 = new Select(monthList);
        //select2.selectByIndex(0);
        
        //WebElement yearList = driver.findElement(By.id("year"));
        //Select select3 = new Select(yearList);
        //select3.selectByIndex(29);
        
        //-----------------------------------------------------------------------------------------------------------------------------
        
        //select by value
        
        //WebElement dateList = driver.findElement(By.id("day"));
		//Select select1 = new Select(dateList);
		//select1.selectByValue("10");
		
		//WebElement monthList = driver.findElement(By.id("month"));
		//Select select2 = new Select(monthList);
        //select2.selectByValue("10");
        
        //WebElement yearList = driver.findElement(By.id("year"));
        //Select select3 = new Select(yearList);
        //select3.selectByValue("1996");
        
        //----------------------------------------------------------------------------------------------------------------------------------------
        
        //select by visibleText
        
        //WebElement dateList = driver.findElement(By.id("day"));
		//Select select1 = new Select(dateList);
		//select1.selectByVisibleText("10");
		
		//WebElement monthList = driver.findElement(By.id("month"));
		//Select select2 = new Select(monthList);
        //select2.selectByVisibleText("Oct");
        
        //WebElement yearList = driver.findElement(By.id("year"));
        //Select select3 = new Select(yearList);
        //select3.selectByVisibleText("2020");
        
        //----------------------------------------------------------------------------------------------------------------------------------------
        
        //by using getOption()----->> fetches all the option methods present in the dropdown
        
        //WebElement dateList = driver.findElement(By.id("day"));
	    //Select select1 = new Select(dateList);
	    //List<WebElement> allOpts = select1.getOptions();
	   // for (WebElement opts : allOpts)
	    //{
	    //	System.out.println(opts.getText());
	    //}
	    
	    
	    //WebElement monthList = driver.findElement(By.id("month"));
		//Select select2 = new Select(monthList);
		//List<WebElement> allOpts = select2.getOptions();
		//for (WebElement opts :allOpts)
		//{
		//	System.out.println(opts.getText());
		//}
        
        WebElement yearList = driver.findElement(By.id("year"));
        Select select3 = new Select(yearList);
        List<WebElement> allOpts = select3.getOptions();
        for (WebElement opts : allOpts)
        {
        	System.out.println(opts.getText());
        }
        
      //---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------  
        
	}

}
