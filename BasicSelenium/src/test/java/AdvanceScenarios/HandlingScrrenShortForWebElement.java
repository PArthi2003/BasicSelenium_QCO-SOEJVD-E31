package AdvanceScenarios;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrrenShortForWebElement {

	private static org.openqa.selenium.io.FileHandler fileHandler;

	public static void main(String[] args) throws IOException{

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.get("https://demowebshop.tricentis.com/");
		
		//WebElement logo = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']"));
		//File temp = logo.getScreenshotAs(OutputType.FILE);
		//File location = new File("./screenshot/logo.png");
		//org.openqa.selenium.io.FileHandler.copy(temp, location);
		
		driver.get("https://www.flipkart.com");
		WebElement groceryLogo = driver.findElement(By.xpath("//img[@alt='Grocery']"));
		File temp = groceryLogo.getScreenshotAs(OutputType.FILE);
		File location = new File("./screenshort/groceryLogo.png");
		//FileHandler.copy(temp, location);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
