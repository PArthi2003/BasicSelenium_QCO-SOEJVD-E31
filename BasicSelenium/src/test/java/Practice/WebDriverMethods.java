package Practice;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {

	public static void main(String[] args) throws Throwable {
		
		
		//WebDriver methods are used for Browser level Actions
		WebDriver driver = new ChromeDriver();
		
		//method1: - get()------->used launching an Application
		driver.get("https://www.flipkart.com");
		
		//method2:- getTitle()---->fetches the current title of the webpage.
	
		String title = driver.getTitle();
		System.out.println(title);
		
		//method3:- getCurrentUrl()----->fetches the current Url of the webpage
		
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		//method4:- getPageSource()------>fetches the source code of the webpage
		String page = driver.getPageSource();
		System.out.println(page);
		
		//method5:-manage()
		//Options opt = driver.manage();
		//Window win = opt.window();
		//win.maximize();
		
		//or
		//driver.manage().window().maximize();
		//driver.manage().window().minimize();	
		//driver.manage().window().fullscreen();
		
		//Dimension size = driver.manage().window().getSize();
		//System.out.println(size.getHeight());
		//System.out.println(size.getWidth());
		
		//Dimension dimension = new Dimension(650, 800);
		//driver.manage().window().setSize(dimension);
		
		Point position = driver.manage().window().getPosition();
		System.out.println(position.getX());
		System.out.println(position.getY());
		
		Thread.sleep(2000);
		Point point = new Point(600, 750);
		driver.manage().window().setPosition(point);
		
		}

}
