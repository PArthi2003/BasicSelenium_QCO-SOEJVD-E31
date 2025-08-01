package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethodsEX {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.flipakrt.com");
		driver.manage().window().maximize();
		
		
		//method:- 1,2 :- sendkeys(),click()
		
		//driver.findElement(By.name("q")).sendKeys("puma");
		//driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//method 3:- submit()
		//WebElement searchbar = driver.findElement(By.name("q"));
		//searchbar.sendKeys("Nike");
		//searchbar.submit();
		
		//---------------------------------------------------------------------------------------------------------
		
		//method 4:- clear()
		
		//driver.get("https://www.saucedemo.com/v1/");
		//WebElement userTextField = driver.findElement(By.id("user-name"));
		//userTextField.sendKeys("Arthi");
		//Thread.sleep(1000);
		//userTextField.clear();
		//Thread.sleep(1000);
		//userTextField.sendKeys("standard_user");
		
		//WebElement passwordTextField = driver.findElement(By.id("password"));
		//passwordTextField.sendKeys("arth123");
		//Thread.sleep(1000);
		//passwordTextField.clear();
		//Thread.sleep(1000);
		//passwordTextField.sendKeys("secret_sauce");
		
		//-------------------------------------------------------------------------------------------------------
		
		//method 5:- isDisplayed()
		
		//driver.get("https://www.facebook.com");
		//WebElement fbLogo = driver.findElement(By.xpath("//img[contains(@class,'fb')]"));
		//if(fbLogo.isDisplayed())
		//{
		//	System.out.println("logo is Displayed");
		//}
		//else 
		//{
		//	System.out.println("logo is not Displayed");
		//}
		
		//driver.get("https://www.amazon.in");
		//WebElement amazonLogo = driver.findElement(By.xpath("//a[contains(@id,'nav-logo')]"));
		//if(amazonLogo.isDisplayed())
		//{
		//	System.out.println("logo is Displayed");
		//}
		//else
		//{
		//	System.out.println("logo is not Displayed");
		//}
		
		//-----------------------------------------------------------------------------------------------------------
		
		//method 6:- isEnabled()
		
		//driver.get("https://www.facebook.com");
		//WebElement element = driver.findElement(By.xpath("//a[text()='Create new account']"));
		//if(element.isEnabled())
		//{
		//	element.click();
		//}
		//else 
		//{
		//	System.out.println("Element is not Enabled");
		//}
		
		//driver.get("https://www.amazon.in");
		//WebElement signin = driver.findElement(By.xpath("//span[text()='Hello, sign in']"));
		//if(signin.isEnabled())
		//{
		//	signin.click();
		//}
		//else 
		//{
		//	System.out.println("Element is not Enabled");
	    //}
		
		//-----------------------------------------------------------------------------------------------------------
		
		//method 7:- isSelected()
		
		//driver.get("https://www.facebook.com");
		//WebElement element = driver.findElement(By.xpath("//a[text()='Create new account']"));
		//if(element.isEnabled())
		//{
		//	element.click();
		//}
		//else 
		//{
		//	System.out.println("Element is not Enabled");
		//}
		
		//Thread.sleep(1000);
		//WebElement radioButton = driver.findElement(By.xpath("//input[@value='1']"));
		//radioButton.click();
		//if(radioButton.isSelected())
		//{
		//	System.out.println("radioButton is Selected");
		//}
		//else
		//{
		//	System.out.println("radioButton is not Selected");
		//}
		
		
		//----------------------------------------------------------------------------------------------------------------------
		
		//method 8:- getLocation()
		
		//driver.get("https://www.facebook.com");
		//WebElement ele = driver.findElement(By.linkText("ಕನ್ನಡ"));
		//System.out.println(ele.getLocation().getX());
		//System.out.println(ele.getLocation().getY());
		
		//driver.get("https://www.amazon.in");
		//WebElement ele = driver.findElement(By.linkText("EN"));
		//System.out.println(ele.getLocation().getX());
		//System.out.println(ele.getLocation().getY());
		
		//---------------------------------------------------------------------------------------------------------------------------------
		
		//method 9:- getSize()
		
		//driver.get("https://www.facebook.com");
		//WebElement ele = driver.findElement(By.linkText("ಕನ್ನಡ"));
		//System.out.println(ele.getSize().getHeight());
		//System.out.println(ele.getSize().getWidth());
		
		//driver.get("https://www.amazon.in");
		//WebElement ele = driver.findElement(By.linkText("EN"));
		//System.out.println(ele.getSize().getHeight());
		//System.out.println(ele.getSize().getWidth());
		
		//----------------------------------------------------------------------------------------------------------------------------------------------
		
		//method 10:- getRect()
		
		//driver.get("https://www.facebook.com");
		//WebElement ele = driver.findElement(By.linkText("ಕನ್ನಡ"));
		//System.out.println(ele.getRect().getX());
		//System.out.println(ele.getRect().getY());
		//System.out.println(ele.getRect().getHeight());
		//System.out.println(ele.getRect().getWidth());
		
		//driver.get("https://www.amazon.in");
		//WebElement ele = driver.findElement(By.linkText("EN"));
		//System.out.println(ele.getRect().getX());
		//System.out.println(ele.getRect().getY());
		//System.out.println(ele.getRect().getHeight());
		//System.out.println(ele.getRect().getWidth());
		
		//------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		//method 11:- getTagName()
		
		 //driver.get("https://www.facebook.com");
		 //String name = driver.findElement(By.cssSelector("[title='Log in to Facebook']")).getTagName();
		 //System.out.println(name);
		
		 //driver.get("https://www.amazon.in");
		 //String name = driver.findElement(By.linkText("Fashion")).getTagName();
		 //System.out.println(name);
		
		//----------------------------------------------------------------------------------------------------------------------------
		
		//method 12:- getAttributeName()
		//driver.get("https://www.facebook.com");
		//WebElement element = driver.findElement(By.cssSelector("[alt='Facebook']"));
		//System.out.println(element.getAttribute("class"));
		
		//method 13:-  getDomAttribute()
		//System.out.println(element.getDomAttribute("src"));
		
		//method 14:-  getDomProperty()
		//driver.get("https://www.flipkart.com");
		//WebElement element = driver.findElement(By.xpath("//span[text()='Grocery']"));
		//System.out.println(element.getDomProperty("autofocus"));
		//System.out.println(element.getDomProperty("contentEditable"));
		
		//WebElement element = driver.findElement(By.xpath("//span[text()='Mobiles']"));
		//System.out.println(element.getDomProperty("textContent"));
		
		//----------------------------------------------------------------------------------------------------------------------------------------------------
		
		//method 15:-  getCSSValue()
		//WebElement element = driver.findElement(By.xpath("//span[text()='Grocery']"));
		//System.out.println(element.getCssValue("text-align"));
		//System.out.println(element.getCssValue("color"));
		
		//WebElement element = driver.findElement(By.xpath("//span[text()='Mobiles']"));
		//System.out.println(element.getCssValue("box-sizing"));
		//System.out.println(element.getCssValue("color"));
		
		//-----------------------------------------------------------------------------------------------------------------------------------

		//method 16:- getAccessibleName()
		
		driver.get("https://www.amazon.in");
		//WebElement element = driver.findElement(By.cssSelector("[name='field-keywords']"));
		//System.out.println(element.getAccessibleName());
		
		//WebElement element1 = driver.findElement(By.cssSelector("[href='/minitv?ref_=nav_avod_desktop_topnav']"));
		//System.out.println(element1.getAccessibleName());
		
		//----------------------------------------------------------------------------------------------------------------------------------
		
		//method 17:- getAriaRole()
		
		//WebElement element = driver.findElement(By.cssSelector("[name='field-keywords']"));
		//System.out.println(element.getAriaRole());
		
		//WebElement element1 = driver.findElement(By.cssSelector("[href='/minitv?ref_=nav_avod_desktop_topnav']"));
		//System.out.println(element1.getAriaRole());
		
		//-------------------------------------------------------------------------------------------------------------------------------
		
		//method 18:- getText()
		driver.findElement(By.cssSelector("[name='field-keywords']")).sendKeys("pumaTshirt");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		 String price = driver.findElement(By.xpath("//span[@class='a-price-whole'][1]")).getText();
		 System.out.println(price);
	}

}
