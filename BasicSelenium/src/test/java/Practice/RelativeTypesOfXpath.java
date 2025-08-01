package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeTypesOfXpath {

	public static void main(String[] args) {
		//Basic Relative Types of xpath:- supports all the Attributes, AttributeName, AttributeValue, html tags
		//and all the visible Text
		//Types:- 
		//xpath by Attribute
		//xpath by visibleText
		//xpath by contains Attribute
		//xpath by contains visibleText
		//symbols:-//----->Traversing the entire html doc/Traversing from parent to any child
		//[ ]---->BackEnds
		//@----->Attribute Symbol (Supports only Attribute values)
		////text()----->visibleText(supports only visibleText)
		//contains()----->removes space,special charcters and numbers from the path
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		
	    //syntax1:-xpath by Attribute
		//AttributeName = "AttributeValue"
		//syntax------>>//htmltag[@AttributeName='AttributeValue']
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("bluetooth");
		driver.findElement(By.xpath("//input[@type='submit']")).click();

		//driver.get("https://www.saucedemo.com/v1/ ");
		//driver.findElement(By.xpath("//input[@type='text']")).sendKeys("standard_user");
		//driver.findElement(By.xpath("//input[@type='password']")).sendKeys("secret_sauce");
		//driver.findElement(By.xpath("//input[@type='submit']")).click();
	
		 //syntax2:-xpath by VisibleText >visibleText<
		//syntax------>//htmltag[text()='AttributeValue']
		driver.findElement(By.xpath("//a[text()='Mobiles']")).click();
		//driver.findElement(By.xpath("//a[text()='New Releases']")).click();
		//driver.findElement(By.xpath("//a[text()='Bestsellers']")).click();
		
		
		//syntax3:- xpath contains Attribute----->remove spaces, special characters and numbers from the path
		//-------->>>  //htmltag[contains(AttributeName, 'AttributeValue')]
		driver.findElement(By.xpath("//input[contains(@type,'te')]")).sendKeys("puma");
		driver.findElement(By.xpath("//input[contains(@id,'nav-search-submit')]")).click();
		
		//syntax4:- xpath contains visibleText()
		//--------->>> //htmltag[contains(text(), 'visibleText')]
		driver.findElement(By.xpath("//a[contains(text(),'Fash')]")).click();
		
		//driver.get("https://www.flipkart.com");
		
		//syntax4:- xpath contains visibleText
		//driver.findElement(By.xpath("//a[contains(text(),'Groce')]")).click();
		
		//syntax3:- xpath contains AttributeName
		//driver.findElement(By.xpath("//input[contains(@type,'te')]")).sendKeys("puma");
		//driver.findElement(By.xpath("//button[contains(@type,'sub')]")).click();
		
		//syntax2:- xpath by visibleText
		//driver.findElement(By.xpath("//span[text()='Mobiles']")).click();
		
		//syntax1:- xpath by Attribute
		//driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Nike");
		//driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		
		}

}
