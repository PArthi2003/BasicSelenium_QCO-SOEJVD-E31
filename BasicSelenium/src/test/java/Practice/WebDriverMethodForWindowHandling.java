package Practice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethodForWindowHandling {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("iphone"); 
		driver.findElement(By.cssSelector("[type=\"submit\"]")).click();
		
		
		//getWindowHandle()----->fetches the Window id where driver is currently in focus
		String win = driver.getWindowHandle();
		System.out.println(win);
		
		//getWindowHandles()--->fetches all the windows ids opened in the Application
		driver.findElement(By.xpath("(//div[@class=\"KzDlHZ\"])[1]")).click();
		Set<String> allWin = driver.getWindowHandles();
		System.out.println(allWin);

		//close()----->closes a single Tab/Window where driver is currently in Focous
		driver.close();
		
		//quit()------>closes all the Tabs/Windows opened in an Application, incliding Browser
		driver.quit();
	}

}
