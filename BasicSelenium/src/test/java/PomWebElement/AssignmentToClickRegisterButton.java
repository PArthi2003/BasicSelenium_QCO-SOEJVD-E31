package PomWebElement;

import java.io.File;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentToClickRegisterButton {

	private static final WebDriver TakesScreenshot = null;

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demowebshop.tricentis.com");
		
		RegisterPage RP = new RegisterPage(driver);
		
		Thread.sleep(1000);
		//click Register Button
		RP.getRegisterButton().click();
		
		//fill the Register Form
		RP.getGenderFemale().click();
		
		RP.getFirstName().sendKeys("Arthi");
		
		RP.getLastName().sendKeys("Puppala");
		
		RP.getEmail().sendKeys("arthipuppala145@gmail.com");
		
		RP.getPassword().sendKeys("abcd@123");
		
		RP.getConfirmPassword().sendKeys("abcd@123");
		
		RP.getFinalRegisterButton().click();
		
		//search a product
		RP.getSearchBox().sendKeys("Books");
		
		RP.getSearchButton().click();
		
		//TakeScreenshort
		org.openqa.selenium.TakesScreenshot TS = (TakesScreenshot)driver;
		
		File temp = TS.getScreenshotAs(OutputType.FILE);
		
		 File permanentLoc = new File("./screenshot/BooksPage.png");
		 
		 org.openqa.selenium.io.FileHandler.copy(temp, permanentLoc);
		 
		 Thread.sleep(1000);
		 //logout
		 
		 RP.getLogoutButton().click();
		 
		 
		 
		
		

	}

}
