package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSVG {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.highcharts.com/demo");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement svg = driver.findElement(By.xpath("//*[name()='svg' and @id='logo-highcharts']"));
		svg.click();
		
		
		
		

	}

}
