package PopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploadPopUps {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.naukri.com/");
		
		Thread.sleep(1000);
		WebElement registerBtn = driver.findElement(By.linkText("Register"));
		registerBtn.click();
		
		Thread.sleep(1000);
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		Thread.sleep(1000);
		WebElement experience = driver.findElement(By.xpath("(//p[@class='main-2'])[1]"));
		experience.click();
		
		WebElement uploadBtn = driver.findElement(By.id("resumeUpload"));
		uploadBtn.sendKeys("C:\\Users\\P ARTHI\\Documents\\Arthi Notes\\R18B.Tech.CSE(DataScience)IIIIVYearTentativeSyllabus.pdf");

	}

}
