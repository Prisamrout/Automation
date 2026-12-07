package Parallel;

import StepDefinations.ScenarioContext;
import com.pages.Actitimecountfeature;
import com.pages.LoginPage;
import com.qa.Driverfactory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import java.util.List;
import java.util.Map;

public class Actitime {
    private LoginPage loginpage;
    private Actitimecountfeature actitimecountfeature;
    
    @Given("User has already logged into the application")
    public void user_has_already_logged_into_the_application(DataTable dataTable) {
        //Data table always return map of list
        List <Map<String,String>> credlist=dataTable.asMaps();
        String uname=credlist.get(0).get("Username");
        String pwd=credlist.get(0).get("Password");
        DriverFactory.getDriver().get("https://online.actitime.com/work2/login.do");
        loginpage=new LoginPage(DriverFactory.getDriver());
        ScenarioContext.setLoginPage(loginpage);
        actitimecountfeature=loginpage.doLogin(uname,pwd);
        ScenarioContext.setActitimecountfeature(actitimecountfeature);

    }

    @Given("User is on Actitime home page")
    public void user_is_on_actitime_home_page() {
        actitimecountfeature = ScenarioContext.getActitimecountfeature();
        String title1=actitimecountfeature.gettileofFeaturepage();
        System.out.println(title1);
    }

    @Then("User gets the home page section")
    public void user_gets_the_home_page_section(DataTable sectionstable) {
       List<String> lsts= sectionstable.asList();
        System.out.println("expected "+lsts);
        actitimecountfeature = ScenarioContext.getActitimecountfeature();
        List<String> lst1=actitimecountfeature.getfeatureList();
        System.out.println("actual section list"+lst1);
    }

    @Then("Actitime features count should be {int}")
    public void actitime_features_count_should_be(Integer expectedcount) {
        actitimecountfeature = ScenarioContext.getActitimecountfeature();
       int count= actitimecountfeature.getfeatureCount();
        System.out.println(count);
    }
}