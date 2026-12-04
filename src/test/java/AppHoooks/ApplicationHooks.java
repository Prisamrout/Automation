package AppHoooks;

import StepDefinations.ScenarioContext;
import com.qa.Driverfactory.DriverFactory;
import com.util.configReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.util.Properties;

public class ApplicationHooks {
//    for precondn we have to lunch browser first and pass the URL,Its hooks responsibility to launch the browser
//   otherwise same steps we have to again and again
//  so add before and after annotation
//Here DriverFactory class will responsible to launch the browser,so we need driverfactory class object and launch the browser

   private DriverFactory driverfactory;
   private WebDriver driver;
   private configReader configreader;
   private Properties prop;

   @Before(order =0)
   public void getProperty() {
       configreader=new configReader();
       //this below will give properties class ref
       prop=configreader.int_prop();
   }

   @Before(order =1)
    public void launchBrowser()
   {
       String browsername=prop.getProperty("browser");
       driverfactory=new DriverFactory();
       driver=driverfactory.initDriver(browsername);
   }
   //For before annoataion order 0 will execute first and then order 1
    //but for after annotaion order1 will execute first and then order 0
    //here at line 42 wew ill get null pointer exception so we have to call int_driver method .you have to store this driver
    //min line 34
   @After(order=0)
    public  void closeBrowser()
   {
       if (driver != null) {
           driver.quit();
       }

   }
   //if any scenario is failed then we will take screenshot ,take help of Scenario object
   @After(order=1)
   public void tearDown(Scenario sc)
   {
       //take Screenshot
       if(sc.isFailed())
       {
           String screenshotName=sc.getName().replaceAll("","_");
           byte[] sourcePath=((TakesScreenshot)driver).getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
           sc.attach(sourcePath,"image/png",screenshotName);
       }
       ScenarioContext.clear();
   }



}
