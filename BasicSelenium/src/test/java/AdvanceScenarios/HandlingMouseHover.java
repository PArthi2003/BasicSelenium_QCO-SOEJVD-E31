package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseHover {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		
		//WebElement USERNAME = driver.findElement(By.id("user-name"));
		//WebElement PASSWORD = driver.findElement(By.id("password"));
		//WebElement LOGIN = driver.findElement(By.id("login-button"));
		
		//case 1:- sendkeys(),click(),perform(),build()
		
		//Actions act = new  Actions(driver);
		//act.sendKeys(USERNAME, "standard_user").perform();
		//act.sendKeys(PASSWORD, "secret_sauce").perform();
		//act.sendKeys(LOGIN).perform();
		
		//case 2:- 
		
		//act.sendKeys(USERNAME, "standard_user").sendKeys(PASSWORD, "secret_sauce").sendKeys(LOGIN).perform();
		
		//case 3:-
		//or by using build ---> we use build when multiple sendkeys are not allowing in single line we use build so that it accepts 
		
		//act.sendKeys(USERNAME, "standard_user").sendKeys(PASSWORD, "secret_sauce").sendKeys(LOGIN).build().perform();
		
		//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
	    
		//method 2:- move toElement()
		
		//driver.get("https://www.flipkart.com");
		//WebElement ele = driver.findElement(By.xpath("//span[text()='Fashion']"));
		//Actions act = new  Actions(driver);
		//act.moveToElement(ele).perform();
		
		//------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		//method 3:- contextClick()
		
		//driver.get("https://www.flipkart.com");
		//WebElement ele = driver.findElement(By.xpath("//span[text()='Grocery']"));
		//Actions act = new  Actions(driver);
		//act.contextClick(ele).perform();
		
		//---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		//method 4:- clickAndHold()
		
		//driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		//WebElement drag = driver.findElement(By.id("draggable"));
		//WebElement drop = driver.findElement(By.id("droppable"));
		
		//Actions act = new Actions(driver) ;
		//act.clickAndHold(drag).perform();
		//act.release(drop).perform();
		
		//or by using build
		//act.clickAndHold(drag).release(drop).build().perform();
		
		//or
		//act.dragAndDrop(drag, drop).perform();
		
		//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		//method 5:- doubleClick()
		
		//driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		//WebElement ele = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		//Actions act = new Actions(driver);
		//act.doubleClick(ele).perform();
		
		//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		//method 6:- moveByOffset()
		
		driver.get("https://www.makemytrip.com");
		
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.moveByOffset(50, 60).click().perform();
		
		//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		
		
		
		
		
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}	

}
