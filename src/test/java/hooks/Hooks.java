package hooks;

import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverFactory;
import utils.ExtentManager;
import utils.ExtentTestManager;
import utils.ScreenshotUtil;

public class Hooks {
    @Before
    public void setUp(Scenario scenario){
        DriverFactory.getDriver();
        ExtentTest test= ExtentManager.getInstance().createTest(scenario.getName());
        ExtentTestManager.setTest(test);
    }
    @After
    public void tearDown(Scenario scenario){
        if(scenario.isFailed()){
            byte[] screenshot= ScreenshotUtil.takeScreenshot(DriverFactory.getDriver(), scenario.getName());
            scenario.attach(screenshot,"image/png", scenario.getName());
//            String path ="target/screenshots/"+scenario.getName()+".png";
//            ScreenshotUtil.saveScreenshot(DriverFactory.getDriver(),path);
            ExtentTestManager.getTest().fail("Test Failed");

        }else{
            ExtentTestManager.getTest().pass("Test Passed");

        }
        DriverFactory.quitdriver();
        ExtentManager.getInstance().flush();
    }

}
