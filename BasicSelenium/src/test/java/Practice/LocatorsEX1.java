package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsEX1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		
		//locator1:- id()
		//syntax:- AttributeName="AttributeValue"
		//driver.findElement(By.id("user-name")).sendKeys("standard_user");
		//driver.findElement(By.id("password")).sendKeys("secret_sauce");
		//driver.findElement(By.id("login-button")).click();

		//Locator2:- name()
		//syntax:- AttributeName="Attribute="AttributeValue"
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		//Locator3:- className()
		//syntax:- AttrinuteName="AttributeValue"
		driver.findElement(By.className("btn_action")).click();
	}
}

