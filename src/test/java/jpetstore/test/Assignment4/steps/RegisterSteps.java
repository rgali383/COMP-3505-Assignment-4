//package jpetstore.test.Assignment4.steps;
//
//import static org.junit.Assert.assertTrue;
//import static org.junit.Assert.fail;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.junit.jupiter.api.Assertions.fail;
//
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.When;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.cucumber.java.en.Then;
//
//
//public class RegisterSteps {
//	WebDriver driver;
//	
//    @Given("I open Chrome browser")
//    public void i_open_chrome_browser() {
//    	WebDriverManager.chromedriver().setup();
//    	driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        
//    }
//    
//	@And("I go to JPetStore register page")
//    public void open_site() {
//        driver.get("http://localhost:8080/jpetstore/actions/Account.action?newAccountForm=");
//    }
//
//	@When("I fill registration form")
//	public void enter_new_credentials(
//				String username, String password, String firstName, String lastName, String email,
//				String phone, String address1, String city, String state, String zip, String country,
//				String languagePreference, String favouriteCategoryId) {
//		
//		 	WebElement usernameField = driver.findElement(By.name("username"));
//	        WebElement passwordField = driver.findElement(By.name("password"));
//	        WebElement repeatPasswordField = driver.findElement(By.name("repeatedPassword"));
//
//	        usernameField.clear();
//	        usernameField.sendKeys(username);
//	        passwordField.clear();
//	        passwordField.sendKeys(password);
//	        repeatPasswordField.sendKeys(password);
//     
//
//	        WebElement firstNameField = driver.findElement(By.name("account.firstName"));
//	        WebElement lastNameField = driver.findElement(By.name("account.lastName"));
//	        WebElement emailField = driver.findElement(By.name("account.email"));
//	        WebElement phoneField = driver.findElement(By.name("account.phone"));
//	        WebElement addressField = driver.findElement(By.name("account.address1"));
//	        WebElement cityField = driver.findElement(By.name("account.city"));
//	        WebElement stateField = driver.findElement(By.name("account.state"));
//	        WebElement zipField = driver.findElement(By.name("account.zip"));
//	        WebElement countryField = driver.findElement(By.name("account.country"));
//
//	        firstNameField.sendKeys(firstName);
//	        lastNameField.sendKeys(lastName);
//	        emailField.sendKeys(email);
//	        phoneField.sendKeys(phone);
//	        addressField.sendKeys(address1);
//	        cityField.sendKeys(city);
//	        stateField.sendKeys(state);
//	        zipField.sendKeys(zip);
//	        countryField.sendKeys(country);
//
//	        //pref
//	        WebElement languageDropdown = driver.findElement(By.name("account.languagePreference"));
//	        WebElement favouriteCategoryDropdown = driver.findElement(By.name("account.favouriteCategoryId"));
//
//	        languageDropdown.sendKeys(languagePreference);
//	        favouriteCategoryDropdown.sendKeys(favouriteCategoryId);
//	        
//		    //SUBMIT FORM
//	        driver.findElement(By.name("newAccount")).click();
//
//    }
//    @Then("account should be created successfully")
//    public void verify_account_created() {
//    	//needs heavy work
//        try {
//            Thread.sleep(2000); // simple wait
//            if (driver.getPageSource().contains("Password fields do not match") ||
//                driver.getPageSource().contains("already exists")) {
//                fail("Account creation failed!");
//            } else {
//                assertTrue(true);
//            }
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//            fail("Test interrupted!");
//        } finally {
//            //driver.quit();
//        }
//    }
//}
