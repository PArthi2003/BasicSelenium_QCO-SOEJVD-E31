package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverSwitchTo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		//method7:- switchTo()------>used to switch driver from one window to another window
		//or
		//switching to popups
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//using this path getting popup
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		
		//from popup it goes back to the main webpage that means it switches to main web page from popup page 
		driver.switchTo().alert().accept();
		
		
		
		
		
		
		
		
		
		
	}		
		
}
