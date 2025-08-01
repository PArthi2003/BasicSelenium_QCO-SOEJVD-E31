package JavaScriptExecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollByMethod {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://doodles.google/");
		driver.manage().window().maximize();
		
		//javascriptExecutor typecasting
		JavascriptExecutor jcs = (JavascriptExecutor)driver;
		
		Thread.sleep(1000);
		//executescript()
		jcs.executeScript("window.scrollBy(0,500)");
		Thread.sleep(1000);
		jcs.executeScript("window.scrollBy(0,1500)");

	}

}
