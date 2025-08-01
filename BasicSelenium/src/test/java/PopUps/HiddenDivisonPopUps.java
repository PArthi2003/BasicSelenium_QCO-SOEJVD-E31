package PopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivisonPopUps {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://makemytrip.com");
		
		Thread.sleep(2000);
		WebElement closeBtn = driver.findElement(By.xpath("//span[@class='commonModal__close']"));
		closeBtn.click();
		
		Thread.sleep(2000);
		WebElement departure = driver.findElement(By.xpath("//span[text()='Departure']"));
		departure.click();
		
		Thread.sleep(2000);
		WebElement date = driver.findElement(By.xpath("//div[@aria-label='Fri Aug 01 2025']"));
		date.click();

	}

}
