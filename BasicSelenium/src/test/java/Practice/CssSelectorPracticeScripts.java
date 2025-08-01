package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorPracticeScripts {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://flipkart.in");
		driver.manage().window().maximize();
		//driver.findElement(By.cssSelector("[type='text']")).sendKeys("puma");
		//driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//driver.findElement(By.cssSelector("[aria-label='Grocery']")).click();
		
		//----------------------------------------------------------------------------------------------------
		//to give some search elements and click on search icon
		driver.get("https://www.amazon.in");
		//driver.findElement(By.cssSelector("[id='twotabsearchtextbox']")).sendKeys("bluetooth");
		//driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//to click on one of the web element in the web page
		//driver.findElement(By.cssSelector("[data-csa-c-content-id='nav_cs_mobiles']")).click();
		//driver.findElement(By.cssSelector("a[data-csa-c-content-id='nav_cs_mobiles']")).click();
		
		driver.findElement(By.cssSelector("input#twotabsearchtextbox")).sendKeys("Nike");
		 

	}

}
