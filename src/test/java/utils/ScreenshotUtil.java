package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static byte[]  takeScreenshot(WebDriver driver,String scenarioname){
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

    }
    public static void saveScreenshot(WebDriver driver,String filepath){
        File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        try{
            Files.copy(src.toPath(), Paths.get(filepath));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
