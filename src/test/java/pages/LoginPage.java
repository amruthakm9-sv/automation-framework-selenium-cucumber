package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.DriverFactory;

public class LoginPage extends BasePage {

    //Locators

    private final By username= By.id("username");
    private final By password=By.id("password");
    private final By loginBtn=By.cssSelector("button[class='radius']");
    private final By successMsg=By.id("flash");

    //Actions
    public void openLoginPage(){
        openUrl(ConfigReader.get("baseurl"));
    }
    public void login(){
        enterText(username,ConfigReader.get("username"));
        enterText(password,ConfigReader.get("password"));
        click(loginBtn);
    }

    public String getSuccessMessage(){
        return getText(successMsg);
    }
}
