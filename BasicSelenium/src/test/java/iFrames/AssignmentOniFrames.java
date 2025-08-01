package iFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentOniFrames {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		Thread.sleep(1000);
		WebElement homeBtn = driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
		homeBtn.click();
		
		Thread.sleep(1000);
		WebElement outerFrame = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		
		driver.switchTo().frame(outerFrame);
		
		WebElement innerFrame = driver.findElement(By.xpath("//iframe"));
		
		driver.switchTo().frame(innerFrame);
		Thread.sleep(1000);
		WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
		input.sendKeys("000000");	
		
		driver.switchTo().defaultContent();
		WebElement maninPage = driver.findElement(By.xpath("//a[@class='analystic']"));
	    maninPage.click();
		driver.quit();
		
	}
}
