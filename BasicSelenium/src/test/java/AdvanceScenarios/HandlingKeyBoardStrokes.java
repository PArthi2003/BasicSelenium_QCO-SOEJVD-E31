package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingKeyBoardStrokes {

	public static void main(String[] args) {
		
		//Handling the KeyboardKeys
		//*using Keys class------->>static in nature----->>Apporach1
		//*using Robot class------->>Non static in nature----->>Apporach2
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		
		//case 1:- 
		//driver.findElement(By.id("user-name")).sendKeys("standard_user");
		//driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		//WebElement Password = driver.findElement(By.id("password"));
		//Password.sendKeys("secret_sauce");
		//Password.sendKeys(Keys.ENTER);
		
		//case 2:-
		//driver.findElement(By.id("user-name")).sendKeys("standard_user");
		//driver.findElement(By.id("password")).sendKeys("secret_sauce",Keys.ENTER);
		
		//case 3:-
		//WebElement USERNAME = driver.findElement(By.id("user-name"));
		//USERNAME.sendKeys("standard_user");
		//USERNAME.sendKeys(Keys.TAB,"secret_sauce", Keys.ENTER);
		
		//case 4:- 
		//driver.findElement(By.id("user-name")).sendKeys("standard_user", Keys.TAB, "secret_sauce", Keys.ENTER);
		
		//---------------------------------------------------------------------------------------------------------------------------------
		
		//control keys
		
		WebElement USERNAME = driver.findElement(By.id("user-name"));
		USERNAME.sendKeys("Qspiders",Keys.CONTROL+"a");
		USERNAME.sendKeys(Keys.CONTROL+"c");
		USERNAME.sendKeys(Keys.TAB,Keys.CONTROL+"v");
		
		


		
		
		

	}

}
