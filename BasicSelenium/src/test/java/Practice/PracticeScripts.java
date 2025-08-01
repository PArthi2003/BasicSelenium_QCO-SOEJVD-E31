package Practice;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class PracticeScripts {

	public static void main(String[] args) {
		
		//launching an empty browser
		WebDriver driver=new ChromeDriver();
		//WebDriver driver=new EdgeDriver();
		
		//method1:- get()method--->used to launching an application
		driver.get("https://Instagram.com");
		//driver.get("https://flipkart.com");
		//driver.get("https://amazon.in");
		//driver.get("https://facebook.com");
		
		//method2:- getTitle()---->fetching the current title of an application
		String title = driver.getTitle();
		System.out.println(title);
		
		//method3:- ---->fetches the current URL of the webpage
		String URL = driver.getCurrentUrl();
		System.out.println(URL);

	}
}

