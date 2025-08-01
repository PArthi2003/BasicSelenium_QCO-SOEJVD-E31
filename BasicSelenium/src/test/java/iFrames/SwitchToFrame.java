package iFrames;

import java.time.Duration;
import java.util.DuplicateFormatFlagsException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToFrame {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		//By index
		//Thread.sleep(1000);
		//driver.switchTo().frame(0);
		//WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
		//Thread.sleep(1000);
		//input.sendKeys("000000");
		
		//By name
		//Thread.sleep(1000);
		//driver.switchTo().frame("SingleFrame");
		//WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
		//Thread.sleep(1000);
		//input.sendKeys("000000");
		
		//By WebElemet
		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='singleframe']"));
		driver.switchTo().frame(iframe);
		Thread.sleep(1000);
		WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
	    Thread.sleep(1000);
		input.sendKeys("000000");
		
		
		//To switch the driver control back using these two methods
		//1:- switch by using parentFrame()
		
		//driver.switchTo().parentFrame();
		//WebElement homeBtn = driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
		//homeBtn.click();
		
		//2:- switch by using defaultContent()
		driver.switchTo().defaultContent();
		WebElement homeBtn = driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
		homeBtn.click();
		
		
	    Thread.sleep(1000);
	    driver.quit();

		
		
		
		
		
		
		

	}

}
