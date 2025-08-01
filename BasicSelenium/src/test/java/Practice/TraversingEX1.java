package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TraversingEX1 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://flipkart.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("iphone");
		driver.findElement(By.className("_2iLD__")).click();
		//Parent child relationship
		//syntax:- /..
		//String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/../../div[2]/div[1]/div[1]/div")).getText();
		//System.out.println(price);
		
		//String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/../..//div[@class='Nx9bqj _4b5DiR']")).getText();
		//System.out.println(price);
		
		//---------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		
		//sibling relationship:- elder sibling to younger sibling
		//syntax:- /following-sibling::------->>> for elder to younger
		//String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/../following-sibling::div//div[@class='Nx9bqj _4b5DiR']")).getText();
		//System.out.println(price);
		
		//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		//sibling relationship:- younger sibling to elder sibling
		//syntax:- /preceding-sibling::--------->> for younger to elder
		//String phonename = driver.findElement(By.xpath("//div[text()='₹84,900']/../../../preceding-sibling::div[@class='col col-7-12']")).getText();
		//System.out.println(phonename);
		
		//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		//Traversing using /parent:: /::child relationship
		//syntax for parent-------->>>  /parent::
		//syntax for child---------->>>  /child::
		String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/parent::div[@class='col col-7-12']/parent::div[@class='yKfJKb row']/child::div[@class='col col-5-12 BfVC2z']/child::div[@class='cN1yYO']/child::div[@class='hl05eU']/child::div[@class='Nx9bqj _4b5DiR']")).getText();
		System.out.println(price);
		
		
	}

}
