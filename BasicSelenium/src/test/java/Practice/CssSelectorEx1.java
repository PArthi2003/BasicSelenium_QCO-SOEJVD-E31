package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorEx1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		
		
		//syntax1:- [AttributeName ='AttributeValue']
		//driver.findElement(By.cssSelector("[type='text']")).sendKeys("standard_user");
		//driver.findElement(By.cssSelector("[data-test='username']")).sendKeys("standard_user");
		//driver.findElement(By.cssSelector("[id='password']")).sendKeys("secret_sauce");
		
		//syntax2:- htmltag[AttributeName='AttributeValue']
		//driver.findElement(By.cssSelector("input[data-test='username']")).sendKeys("standard_user");
		//driver.findElement(By.cssSelector("input[id='password']")).sendKeys("secret_sauce");
		
		//syntax3:- #-----> supports inly id AttributeName
		//syntax:----->AttributeValue
		driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		
		//syntax4:- #---->supports only id AttributeName
		//syntax:----->htmltag#AttributeValue
		driver.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");
		
		//syntax5:- .------->supports only className
		//syntax:------->AttributeValue
		//driver.findElement(By.cssSelector(".btn_action")).click();	
		
		//syntax6:-  
		//syntax:------htmltag.AttributeValue
		driver.findElement(By.cssSelector("input.btn_action")).click();	
		
		
	}

}
