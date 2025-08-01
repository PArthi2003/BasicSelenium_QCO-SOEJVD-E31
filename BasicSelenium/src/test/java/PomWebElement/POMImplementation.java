package PomWebElement;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class POMImplementation {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.flipkart.com");
		
		//Implementation using getters
		//FlipkartPage page = new FlipkartPage(driver);
		//page.getSearchBar().sendKeys("Nike");
		//page.getSearchIcon().click();
		
		//Implementation using Business Logics
		FlipkartPage page = new FlipkartPage(driver);
		page.searchPrd("Nike");

	}

}
