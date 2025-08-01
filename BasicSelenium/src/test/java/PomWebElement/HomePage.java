package PomWebElement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText = "Register")
	private WebElement registerButton;
	
	private WebElement LoginButton;
	
	private WebElement shopperCart;

	public WebElement getRegisterButton() {
		return registerButton;
	}

	public WebElement getLoginButton() {
		return LoginButton;
	}

	public WebElement getShopperCart() {
		return shopperCart;
	}
	

}
