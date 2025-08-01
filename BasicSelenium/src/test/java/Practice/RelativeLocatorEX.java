package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorEX {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		//driver.findElement(By.linkText("Log in")).click();
		//driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		//starts-with()
		//syntax1:- //htmltag[starts-with(@AttributeName,'AttributeValue')]
		//syntax2:- //htmltag[starts-with(text(),'VisibleText')]
		
		//String txtMsg = driver.findElement(By.xpath("//span[starts-with(text(),'Login was')]")).getText();
		//System.out.println(txtMsg);
		
		
		//ends-with() will not support all the elements
		//syntax1:- htmltag[ends-with(@AttributeName,'AttributeValue']
		//syntax2:- htmltag[ends-with(text(),'VisibleText')]
	    //String txtMsg = driver.findElement(By.xpath("//span[ends-with(text(),'try again.')]")).getText();
	    // System.out.println(txtMsg);
		
		//------------------------------------------------------------------------------------------------------------------------
		
		//Relative Locator:-
		//*above()
		//*below()
		//*toLeft()
		//*toRight()
		//*near()
		
		//syntax of near():- driver.findElement(RelativeLocator.with(By.tagName("").near(ref);
		//WebElement ele = driver.findElement(By.xpath("//input[@value='Search store']"));
		//driver.findElement(RelativeLocator.with(By.tagName("input")).near(ele)).click();
		
		//WebElement searchIcon = driver.findElement(By.xpath("//input[@type='submit']"));
		//driver.findElement(RelativeLocator.with(By.tagName("input")).near(searchIcon)).sendKeys("Books");
	
		//toRightof:- 
	    //WebElement refEle = driver.findElement(By.xpath("//input[@value='Search store']"));
	    //driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(refEle)).click();
	   
		//toLeftof:-
	   //WebElement refEle = driver.findElement(By.cssSelector("[type=\"submit\"]"));
	   //driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(refEle)).sendKeys("Mobiles");
		
		//above:-
		driver.findElement(By.linkText("Log in")).click();
		WebElement refEle = driver.findElement(By.id("Password"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).above(refEle)).sendKeys("abc@gmail.com");
		
		WebElement Ele = driver.findElement(By.xpath("//input[@class='email']"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(Ele)).sendKeys("abc123");
	    
	
	
	
	}

}
