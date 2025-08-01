package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GroupByIndexEx {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://flipkart.com");
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("(//div[@class='YBLJE4'])[1]")).click();
		driver.findElement(By.xpath("(//div[@class='YBLJE4'])[2]")).click();

	}

}
