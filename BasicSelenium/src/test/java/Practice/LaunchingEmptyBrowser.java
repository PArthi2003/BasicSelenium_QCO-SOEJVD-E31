package Practice;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.EdgeDriverManager;

public class LaunchingEmptyBrowser {

	public static void main(String[] args) {
		
		
		//case1:-Selenium webDriver :-3.141.59, Browser-Server:- chromeDriver-win64
		
		//String Key = "webdriver.chrome.driver";
		//String value ="C:\\Users\\P ARTHI\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe";
		//System.setProperty(Key, value);
		//WebDriver driver=new ChromeDriver();
		
		//driver.get("https://www.amazon.com");
		
		
		//case2:-
		
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver=new ChromeDriver();
		
		//WebDriverManager.firefoxdriver().setup();
		//WebDriver driver=new FirefoxDriver();
		
		//WebDriverManager.edgedriver().setup();
		//WebDriver driver=new EdgeDriver();
		
		//driver.get("https://www.amazon.com");

		//case3:- Selenium webdriver:-4.33.0, webdrivermanager:-6.1.0
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver=new ChromeDriver();
	
		//case4:
		WebDriver driver=new ChromeDriver();
	}

}
