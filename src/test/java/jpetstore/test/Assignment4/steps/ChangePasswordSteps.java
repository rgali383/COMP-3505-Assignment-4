package jpetstore.test.Assignment4.steps;

//import static org.junit.Assert.assertTrue;
//import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.cucumber.java.en.Then;



public class ChangePasswordSteps {
	WebDriver driver;

	@Given("I open Chrome browser to change password")
	   public void i_open_chrome_browser() {
    	WebDriverManager.chromedriver().setup();
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:8080/jpetstore/actions/Account.action?signonForm=");

        
    }
	
	@And("I login to JPetStore with valid {string} and {string} combination")
	 public void enter_credentials(String username, String password) {
        WebElement usernameField = driver.findElement(By.name("username"));
        WebElement passwordField = driver.findElement(By.name("password"));

        //JPetStore is buggy: Clear any pre-filled values
        usernameField.clear();
        passwordField.clear();

        // Enter test credentials
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);

        driver.findElement(By.name("signon")).click();

	}
	@When("I change my password for {string}")
	 public void enter_credentials_and_newpassword(String newpassword) {
		driver.get("http://localhost:8080/jpetstore/actions/Account.action?editAccountForm=");
	
		WebElement passwordField = driver.findElement(By.name("password"));
        WebElement repeatPasswordField = driver.findElement(By.name("repeatedPassword"));
        
        passwordField.sendKeys(newpassword);
        repeatPasswordField.sendKeys(newpassword);
        driver.findElement(By.name("editAccount")).click();
        //driver.get("https://localhost:8080/jpetstore/actions/Account.action?signoff=");
	}
	@Then("password should be updated with {string} and {string}")
	public void valid_new_credentials(String username, String newpassword) {
		driver.get("http://localhost:8080/jpetstore/actions/Account.action?signonForm=");
		
		 WebElement usernameField = driver.findElement(By.name("username"));
	     WebElement passwordField = driver.findElement(By.name("password"));

	        //JPetStore is buggy: Clear any pre-filled values
	     usernameField.clear();
	     passwordField.clear();

	        // Enter test credentials
	     usernameField.sendKeys(username);
	     passwordField.sendKeys(newpassword);
	     driver.findElement(By.name("signon")).click();
	     //////
		        try {
		            // Wait up to 5 seconds
		            int attempts = 0;
		            boolean success = false;
		            while (attempts < 5) {
		                if (driver.getPageSource().contains("Password fields do not match") ||
		                    driver.getPageSource().contains("One or more required filed does not have a value")) {
		                    
		                	System.out.println("Account creation failed!");
		                    fail("Account creation failed!");
		                    
		                } else if (driver.getPageSource().contains("Welcome")) { // page contains Welcome after successful register
		                    success = true;
		                    break;
		                }
		                Thread.sleep(1000);
		                attempts++;
		            }

		            if (success) {
		                System.out.println("Account creation successful");
		                assertTrue(true);
		            } else {
		                fail("Account creation not confirmed!");
		            }

		        } catch (Exception e) {
		            System.out.println("Test was not successful (exception)");
		            fail("Test interrupted!");
		        } finally {
		            driver.quit();
		        }
		    }

	
}