package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory {
   
	WebDriver driver;
	
	 public LoginPageFactory(WebDriver driver)
	    {
	    	this.driver=driver;
	    	PageFactory.initElements(driver, this);
	    }
	@FindBy(name="user[user_name]")
	WebElement email;
	
	@FindBy(name="user[password]")
	WebElement password;
	
	@FindBy(className="signin-btn")
	WebElement Btn;
	
	public void mail(String name)
	{
		email.sendKeys(name);
	}
	public void pwd(String pwd)
	{
		password.sendKeys(pwd);
		
	}
	public void login1()
	{
		Btn.click();
	}
	
	
}
