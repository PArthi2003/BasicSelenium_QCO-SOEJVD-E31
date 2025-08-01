package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethods {

	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		//driver.navigate().to("https://www.amazon.in");----> this is used to launching an App
		//navigate().to() is not recommended in real time
		
		driver.get("https://www.flipkart.com");
		
		Thread.sleep(1000);
		driver.navigate().back();//---->navigating to back webpage
		
		Thread.sleep(1000);
		driver.navigate().forward();//----->navigating to forward webpage
		
		Thread.sleep(1000);
		driver.navigate().refresh();//------>refreshing the webpage
		
		
		
		
		
	}

}
