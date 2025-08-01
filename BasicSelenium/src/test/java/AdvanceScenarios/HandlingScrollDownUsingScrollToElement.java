package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingScrollDownUsingScrollToElement {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		WebElement googleLink = driver.findElement(By.xpath("//a[text()='Google+']"));
		Thread.sleep(1000);
		act.scrollToElement(googleLink).perform();
	}

}
