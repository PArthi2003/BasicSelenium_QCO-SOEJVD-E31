package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByMultipleAttribute {

	public static void main(String[] args) {
		//   AND                  OR
		//   F F = F           F F = F
		//   F T = F           F T = T
		//   T F = F           T F = T
		//   T T = T           T T = T
		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		
		//synatx1:- //htmltag[@AttributeName = 'AttributeValue' and @AttributeName = 'AttributeValue']
		driver.findElement(By.xpath("//input[@type='text' and @id='twotabsearchtextbox']")).sendKeys("Nike");
		
		//syntax2:- //htmltag[@AttributeName ='AttributeValue' or @AttributeName = 'AttributeVlue']
		driver.findElement(By.xpath("//input[@type='submit' or value='Go' ]")).click();
		
		//syntax3:- //htmltag[@text() = 'visibleText' and @AttributeName = 'AttributeValue']
		driver.findElement(By.xpath("//a[text()='Fashion' and @href='/gp/browse.html?node=6648217031&ref_=nav_cs_fashion' ]")).click();
		   //or
		driver.findElement(By.xpath("//a[text()='Fashion' or @href='/gp/browse.html?node=6648217031&ref_=nav_cs_fashion' ]")).click();
		
		//syntx4:- //htmltag[text() = 'AttributeValue and contains(@AttributeName,'AttributeValue')]
		//using contains AttributeName
		driver.findElement(By.xpath("//a[text()='Fashion' and contains(@href,'/gp/browse.html?')]")).click();
		    //or
		driver.findElement(By.xpath("//a[text()='Fashion' or contains(@href,'/gp/browse.html?')]")).click();
		
		//syntax5:- //htmltag[contains(text(),'visibleText') and @AttributeName = 'AttributeValue']
		//driver.findElement(By.xpath("//a[contains(text()='Fash') and @href,'/gp/browse.html?']")).click();
		     //or
		driver.findElement(By.xpath("//a[contains(text()='Fash') and @href,'/gp/browse.html?']")).click();
		
		
		driver.get("https://www.flipkart.com");
		//syntax1:-//htmltag[@AttributeName = 'AttributeValue' and @AttributeName = 'AttributeValue'] 
		//driver.findElement(By.xpath("//input[@type='text' and @title='Search for Products, Brands and More']")).sendKeys("iphone");
		//driver.findElement(By.xpath("//button[@type='submit' and @aria-label='Search for Products, Brands and More']")).click();
		
		//syntax2:- //htmltag[@AttributeName ='AttributeValue' or @AttributeName = 'AttributeVlue']
		//driver.findElement(By.xpath("//input[@name='q' or @autocomplete='off']")).sendKeys("watches");
		//driver.findElement(By.xpath("//button[@aria-label='Search for Products, Brands and More' or @title='Search for Products, Brands and More']")).click();
		
		//syntax3:- //htmltag[@text() = 'visibleText' or @AttributeName = 'AttributeValue']
		//driver.findElement(By.xpath("//span[text()='Electronics' or @class='YBLJE4']")).click();
		
		
		
		
		
		
		
		


	}

}
