package PopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PopUpsUsingSimpleAlertTest {

	@Test
	public void PopUpsUsingSimpleAlertTest() throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		WebElement searchBtn = driver.findElement(By.xpath("//input[@type ='submit']"));
		searchBtn.click();
		
		Alert alertMsg = driver.switchTo().alert();
		Thread.sleep(3000);
		alertMsg.accept();
		
		driver.quit();
		
		
		
		
	}

}
 