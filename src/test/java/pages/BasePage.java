package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(){
        this.driver= DriverFactory.getDriver();
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));

    }
     //common methods
    public void openUrl(String url){
        driver.get(url);
    }
    public void click(By locator){
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    public void enterText(By locator,String Text){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(Text);

    }
    public String getText(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
    public boolean isDisplayed(By locator){
        return  wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
    }

}
