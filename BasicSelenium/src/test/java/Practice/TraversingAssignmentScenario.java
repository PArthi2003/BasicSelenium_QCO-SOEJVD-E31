package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TraversingAssignmentScenario {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.prokabaddi.com/standings");
		driver.manage().window().maximize();
		
		//Traversing using Parent child relationship
		//String matcheswon = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-won']")).getText();
		//System.out.println("total numbrer of matches wom----->"+matcheswon);
		
		//Traversing using Parent child relationship
		//String matcheslost = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-lost']")).getText();
		//System.out.println("total numbrer of matches lost----->"+matcheslost);
		
		//Traversing using Parent child relationship
		//String scoredifference = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data score-diff']")).getText();
		//System.out.println("total numbrer of scoredifference----->"+scoredifference);
		
		//Traversing using Parent child relationship
		//String matchespoints = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data points']")).getText();
		//System.out.println("total number of points----->"+matchespoints);
		
		
		//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		//----------->>Following-sibling relationship<<--------------
		
		//Traversing using following-sibling relationship
		//String matcheswon = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data matches-won']")).getText();
		//System.out.println("total number of matches won----> "+matcheswon);
		
		//Traversing using following-sibling relationship
		//String matcheslost = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data matches-lost']")).getText();
		//System.out.println("total number of matches lost-----> "+matcheslost);
		
		//Traversing using following-sibling relationship
		//String scoredifference = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data score-diff']")).getText();
		//System.out.println("total number of score differnce------> "+scoredifference);
		
		//Traversing using following-sibling relationship
		//String matchespoints = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data points']")).getText();
		//System.out.println("total number of matches points-----> "+matchespoints);
		
		//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        
		//------------>>>Preceding-sibling relationship<<<---------------
	
		//Traversing using preceding-sibling relationship
		//String scoredifference = driver.findElement(By.xpath("//p[text()='84']/../preceding-sibling::div[@class='table-data score-diff']")).getText();
		//System.out.println("total number of score difference-------> "+scoredifference);
		
		//Traversing using preceding-sibling relationship
		//String matcheslost = driver.findElement(By.xpath("//p[text()='84']/../preceding-sibling::div[@class='table-data matches-lost']")).getText();
		//System.out.println("total number of matches lost-------> "+matcheslost);
		
		//Traversing using preceding-sibling relationship
		//String matcheswon = driver.findElement(By.xpath("//p[text()='84']/../preceding-sibling::div[@class='table-data matches-won']")).getText();
		//System.out.println("total number of matches won--------> "+matcheswon);
		
		//Traversing using preceding-sibling relationship
		//String teamname = driver.findElement(By.xpath("//p[text()='84']/../preceding-sibling::div[@class='table-data team']//p[@class='name']")).getText();
		//System.out.println("team name is ------> "+teamname);
		
		//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		//syntax:- for ancestor relationship----->>>/ancestor::
		//syntax:- for descendant relationship----->>>/descendant::
		//Traversing using ancestor and descendant relationsfhip
		//String matcheswon = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/ancestor::div[@class='row-head']//div[@class='table-data matches-won']")).getText();
		//System.out.println("total number of matches won------------> "+matcheswon);
		//String matcheswon = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/ancestor::div[@class='row-head']/descendant::div[@class='table-data matches-won']")).getText();
		//System.out.println("total number of matches won----------> "+matcheswon);
	     
		//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		
		
		
	
	}

}
