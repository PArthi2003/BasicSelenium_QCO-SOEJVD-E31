package DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CommonDataProperties {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.facebook.com");
		
		//step 1:- create object for fileInputStream
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.properties");
		
		//step2:- create object for file type
		Properties pObj = new Properties();
		
		//step 3:- Load the file
		pObj.load(fis);
		
		//step 4:- Read the data using getProperty()
		
		String BROWSER = pObj.getProperty("browser");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("username");
		String PASSWORD = pObj.getProperty("password");
		
		System.out.println("BROWSER"+" "+BROWSER);
		System.out.println("URL"+" "+URL);
		System.out.println("USERNAME"+" "+USERNAME);
		System.out.println("PASSWORD"+" "+PASSWORD);


	
	
		
		

	}

}
