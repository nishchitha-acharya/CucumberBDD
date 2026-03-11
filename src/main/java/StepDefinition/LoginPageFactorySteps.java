package StepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageFactory.LoginPageFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginPageFactorySteps {
	
	
	LoginPageFactory login;
	static WebDriver driver;
	
	
	@Given("user is on login page")
	public void user_is_on_login_page() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://meetingapi.mastmojo.com/pages/my_corner#overview");
		
	}
	@When("user enters {string} and {string}")
	public void user_enters_and(String email, String password) {
	    // Write code here that turns the phrase above into concrete actions
		login = new LoginPageFactory(driver);
		login.mail(email);
		login.pwd(password);
		
		//driver.findElement(By.xpath("//*[@id=\"sign_in_form\"]/input[1]")).sendKeys(email);
	    //driver.findElement(By.name("user[password]")).sendKeys(password);
	    
	 }
	@And("user clicks on login button")
	public void user_clicks_on_login_button() {
	    // Write code here that turns the phrase above into concrete actions
		login = new LoginPageFactory(driver);
		login.login1();
	    //driver.findElement(By.className("signin-btn")).click();
	    //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    
	}
	@And("user quit driver")
	
	public void user_quit()
	{
	driver.close();
	
}

	
}

