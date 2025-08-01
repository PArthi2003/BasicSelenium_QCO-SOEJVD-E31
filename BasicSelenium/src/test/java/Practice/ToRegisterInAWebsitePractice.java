package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToRegisterInAWebsitePractice {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/register ");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("[id='gender-female']")).click();
		driver.findElement(By.cssSelector("[id='FirstName']")).sendKeys("Puppala");
		driver.findElement(By.cssSelector("[id='LastName']")).sendKeys("Arthi");
		driver.findElement(By.cssSelector("[id='Email']")).sendKeys("arthi5@gmail.com");
		driver.findElement(By.cssSelector("[id='Password']")).sendKeys("Arthi123");
		driver.findElement(By.cssSelector("[id='ConfirmPassword']")).sendKeys("Arthi123");
		driver.findElement(By.cssSelector("[id='register-button']")).click();
		}

}
