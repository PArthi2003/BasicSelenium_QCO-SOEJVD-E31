package JavaScriptExecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToMethod {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://doodles.google/");
		driver.manage().window().maximize();
		
		//javascriptExecutor Typecasting
		JavascriptExecutor jcs = (JavascriptExecutor)driver;
		Thread.sleep(1000);
		
		//Extreme Bottom scroll
		jcs.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		Thread.sleep(1000);
		
		//scrollTo
		jcs.executeScript("window.scrollTo(0,500)");
		Thread.sleep(1000);
		
		//Extreme Top scroll
		jcs.executeScript("window.scrollTo(0,-document.body.scrollHeight)");
		Thread.sleep(1000);
		jcs.executeScript("window.scrollTo(0,1500)");
	}

}
