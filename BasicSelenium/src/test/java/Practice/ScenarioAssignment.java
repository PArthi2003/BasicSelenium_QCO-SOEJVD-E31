package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScenarioAssignment {

	public static void main(String[] args) {
		
		int priceInt[] = new int[30];
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		//searching  for iphone and clicking the search button
		driver.findElement(By.className("Pke_EE")).sendKeys("iphone");
		driver.findElement(By.className("_2iLD__")).click();
		
		//get all the phone names and their prices
		List<WebElement> allNames = driver.findElements(By.className("KzDlHZ"));
		List<WebElement> allPrices = driver.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));
		
		String pricestring;
	    for(int i=0; i<allPrices.size(); i++){
	    	pricestring= allPrices.get(i).getText().substring(1).replace(",", "");
			priceInt[i] = Integer.parseInt(pricestring);
			if(priceInt[i]<=70000)
				System.out.println(allNames.get(i).getText()+" "+priceInt[i]);
			
		}
	}

}
