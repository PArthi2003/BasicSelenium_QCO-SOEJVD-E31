package PopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUpsUsingPromptAlert {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		
		WebElement clickMeBtn = driver.findElement(By.xpath("(//button[text()='Click Me'])[3]"));
		clickMeBtn.click();
		
		Thread.sleep(1000);
		Alert alertMsg = driver.switchTo().alert();
		alertMsg.getText();
		Thread.sleep(1000);
		alertMsg.accept();

	}

}