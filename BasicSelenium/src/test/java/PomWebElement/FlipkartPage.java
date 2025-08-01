package PomWebElement;

import java.util.jar.Attributes.Name;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlipkartPage {
	
	
	//Initialization
	WebDriver driver;
	
	public FlipkartPage(WebDriver driver) 
	{
		
		PageFactory.initElements(driver, this);
	}

	//Elements Declaration
	@FindAll({@FindBy(name = "q"),@FindBy(css = "input[title='Search for Products, Brands and More']")})
	private WebElement searchBar;
	
	@FindAll({@FindBy(xpath = "//button[@type='submit']"),@FindBy(xpath = "//button[contains(aria-lable,'Search for Products, Brands and More']")})
	private WebElement searchIcon;

	
	//getter methods
	public WebElement getSearchBar() {
		return searchBar;
	}

	public WebElement getSearchIcon() {
		return searchIcon;
	}
	
	
	//Business Logic
	/**
	 * This method is used to search producy
	 * param ele
	 * @author P ARTHI
	 */
	public void searchPrd(String ele)
	{
		searchBar.sendKeys("Nike");
		searchIcon.click();
	}
}
