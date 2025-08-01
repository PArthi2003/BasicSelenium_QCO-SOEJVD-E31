package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AssignmentForCommonDataProperties {

	public static void main(String[] args) throws IOException {
		
		//Initializing driver globally
		WebDriver driver = null;
		
		//step 1:- Create object for FileInputStream
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.properties");
		
		//step 2:- Create file type object
		Properties pObj = new Properties();
		
		//step 3:- Load the file
		pObj.load(fis);
		
		//step 4:- Read the data
		String BROWSER = pObj.getProperty("browser");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("username");
		String PASSWORD = pObj.getProperty("passwod");
		
		System.out.println("BROWSER"+" "+BROWSER);
		System.out.println("URL"+" "+URL);
		System.out.println("USERNAME"+" "+USERNAME);
		System.out.println("PASSWORD"+" "+PASSWORD);
		
		if(BROWSER.equals("chrome"))
		{
			driver = new ChromeDriver();
			System.out.println("chrome");
		}
		else
			if(BROWSER.equals("edge"))
			{
				driver = new EdgeDriver();
				System.out.println("edge");
			}
			else
				if(BROWSER.equals("firefox"))
				{
					driver = new FirefoxDriver();
					System.out.println("firefox");
				}
				else
				{
					System.out.println("Invalid Browser");
				}
		
		driver.manage().window().maximize();
		
		driver.get(URL);
	}

}
