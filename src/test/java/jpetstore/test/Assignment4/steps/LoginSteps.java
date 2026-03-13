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
//import java.util.List;

public class LoginSteps {

    WebDriver driver;

    @Given("I open Chrome browser for login")
    public void i_open_chrome_browser() {
    	WebDriverManager.chromedriver().setup();
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @And("I go to JPetStore login page")
    public void open_site() {
        driver.get("http://localhost:8080/jpetstore/actions/Account.action?signonForm=");
    }

    @When("I enter valid {string} and {string} combination")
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
        //Thread.sleep(2000);
    }

    @Then("I should be able to login successfully")
    public void i_should_be_able_to_login_successfully() throws Throwable {

        try {
            // wait up to 5 seconds for the element
            int attempts = 0;
            WebElement element = null;
            while (attempts < 5) {
                try {
                    element = driver.findElement(By.id("Welcome"));
                    if (element.isDisplayed()) {
                        break;
                    }
                } catch (Exception ignored) {}
                Thread.sleep(1000); // wait 1 second and try again
                attempts++;
            }

            if (element != null && element.isDisplayed()) {
                System.out.println("Login was successful");
                assertTrue(true);
            } else {
                System.out.println("Login was not successful (element 'Welcome' not found)");
                fail();
            }

        } catch (Exception e) {
            System.out.println("Login was not successful (exception)");
            fail();
        } finally {
            driver.quit();
        }
    }
    
}