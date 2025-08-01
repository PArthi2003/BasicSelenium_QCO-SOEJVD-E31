package JavaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollIntoViewMethod {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://doodles.google/");
		driver.manage().window().maximize();
		
		WebElement btn = driver.findElement(By.linkText("See all results"));
		
		//javaExecutor Typecsating
		JavascriptExecutor jcs = (JavascriptExecutor)driver;
		jcs.executeScript("arguments[0].scrollIntoView(true)",btn);
		

	}

}
