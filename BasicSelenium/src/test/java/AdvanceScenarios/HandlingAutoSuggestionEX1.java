package AdvanceScenarios;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAutoSuggestionEX1 {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		//driver.findElement(By.name("q")).sendKeys("Nike");
		
		//Thread.sleep(1000);
		
	    //List<WebElement> allSugg = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']"));
		
		//for (WebElement sugg : allSugg)
		//{
		//	System.out.println(sugg.getText());
		//	if(sugg.getText().contains("nike running shoes"))
		//	{
		//		Thread.sleep(1000);
		//		sugg.click();
		//	}
		//	
		//	
		//}
		
		//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		driver.get("https://www.amazon.in");
		
		 driver.findElement(By.name("field-keywords")).sendKeys("puma shoes");
		 
		 Thread.sleep(1000);
		 
		  List<WebElement> allSugg = driver.findElements(By.xpath("//div[@class='left-pane-results-container']"));
		  
		  for (WebElement sugg : allSugg)
		  {
			  System.out.println(sugg.getText());
			  if(sugg.getText().contains("puma shoes for man sports"))
			  {
				  Thread.sleep(1000);
				  sugg.click();
			  }
		  }
	
		

	}

}
