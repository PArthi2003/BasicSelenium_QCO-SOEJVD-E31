package AdvanceScenarios;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingScrollDownUsingScrollByAmount {

	public static void main(String[] args) throws Throwable {
		 WebDriver driver = new ChromeDriver();
		 //driver.get("https://demowebshop.tricentis.com/");
		 driver.manage().window().maximize();
		 
		 //Actions act = new Actions(driver);
		 //vertical scroll
		 
		 //scrolldown
		 //act.scrollByAmount(0, 500).perform();
		 //Thread.sleep(1000);
		 //scrollup
		 //act.scrollByAmount(0, -300).perform();
		 
		 driver.get("https://www.amazon.com");
		 
		 Actions act = new Actions(driver);
		 //horizontal scroll
		 
		 //right scroll
		 act.scrollByAmount(100, 0);
		 
		 

	}

}
