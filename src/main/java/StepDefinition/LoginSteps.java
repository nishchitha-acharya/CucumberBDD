/*package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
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
		driver.findElement(By.xpath("//*[@id=\"sign_in_form\"]/input[1]")).sendKeys(email);
	    driver.findElement(By.name("user[password]")).sendKeys(password);
	    
	  
	}
	
	
	
	//@Then("user enters email and password")
	//public void user_enters_email_and_password() {
	    
	//	driver.findElement(By.xpath("//*[@id=\"sign_in_form\"]/input[1]")).sendKeys("kanan@karnab.com");
     //   driver.findElement(By.name("user[password]")).sendKeys("Welcome@123");
    
		
	//}

	@And("user clicks on login button")
	public void user_clicks_on_login_button() {
	    // Write code here that turns the phrase above into concrete actions
	    driver.findElement(By.className("signin-btn")).click();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    
	}

//	@Then("user will be navigated to Home page")
//	public void user_will_be_navigated_to_home_page() {
//	    // Write code here that turns the phrase above into concrete actions
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
//		driver.findElement(By.xpath("//*[@id=\"myCornerAsideLink\"]/a/div[2]"));
//	    throw new io.cucumber.java.PendingException();
//	}
	@And("user quit driver")
	
		public void user_quit()
		{
		driver.close();
		
	}

}*/
