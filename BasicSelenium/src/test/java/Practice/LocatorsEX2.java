package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsEX2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		//locator4:- linkText()
		//syntax:- >visibleText<
		//driver.findElement(By.linkText("Mobiles")).click();
		
		driver.get("https://www.amazon.in");
		//driver.findElement(By.linkText("MX Player")).click();
		
		//locator5:- PartiallinkText()
		//syntax:- >visibleText<
		driver.findElement(By.partialLinkText("New")).click();
		driver.findElement(By.partialLinkText("Customer")).click();
		//driver.findElement(By.partialLinkText("Flight Bookings")).click();
		//driver.findElement(By.partialLinkText("Flight")).click();
	}

}
