package stepdefinitons;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.ExtentTestManager;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {
    LoginPage loginPage= new LoginPage();

    @Given("user is on login page")
    public void openLoginPage(){
        loginPage.openLoginPage();
        ExtentTestManager.getTest().info("Opened login page");
    }
    @When("user login with valid credentials")
    public void enterCredentials(){
        loginPage.login();
    }
    @Then("user should see success message")
    public void verifyLogin(){
        assertTrue(loginPage.getSuccessMessage().contains("You logged into a secure area!"));
    }
}
