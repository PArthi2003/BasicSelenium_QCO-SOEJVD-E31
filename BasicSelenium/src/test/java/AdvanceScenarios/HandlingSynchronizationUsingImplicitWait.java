package AdvanceScenarios;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSynchronizationUsingImplicitWait {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
		
		//driver.get("https://www.shoppersstack.com");
		
		//WebElement loginbtn = driver.findElement(By.id("loginBtn"));
		//loginbtn.click();
		
		driver.get("https://demowebshop.tricentis.com/register");
	    WebElement btn = driver.findElement(By.linkText("Books"));
	    btn.click();
	    
		

	}

}
