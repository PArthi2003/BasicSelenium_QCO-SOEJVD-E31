package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorPractice {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://facebook.com");
		driver.manage().window().maximize();
		
		//locator:-1 id()
		//driver.findElement(By.id("email")).sendKeys("abc@gmail.com");//--->working
		//driver.findElement(By.id("pass")).sendKeys("Apple");//---->working
		//locator2:- name()
		//driver.findElement(By.name("login")).click();
		
		
		driver.get("https://www.amazon.in");
		
		//locator1:- id()
		//driver.findElement(By.id("twotabsearchtextbox")).sendKeys("puma");  //---->working
		
		//locator2:- name()
		driver.findElement(By.name("field-keywords")).sendKeys("puma");  //----->working
		
		//locator3:- className()
		//driver.findElement(By.className("nav-input nav-progressive-attribute")).sendKeys("puma");  //--->not working
		
		
		
		
		
	}

}
