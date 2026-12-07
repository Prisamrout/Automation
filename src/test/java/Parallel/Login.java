package Parallel;

import StepDefinations.ScenarioContext;
import com.pages.LoginPage;
import com.qa.Driverfactory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class Login {
    private static String title;
    
    @Given("User is on Login Page")
    public void user_is_on_login_page() {
        DriverFactory.getDriver().get("https://online.actitime.com/work2/login.do");
        LoginPage loginpage = new LoginPage(DriverFactory.getDriver());
        ScenarioContext.setLoginPage(loginpage);
    }

    @When("User gets the title of the page")
    public void user_gets_the_title_of_the_page() {
        LoginPage loginpage = ScenarioContext.getLoginPage();
        title = loginpage.getLoginPagetitle();
        System.out.println("Login page title is: "+title);
    }

    @Then("Page title should be {string}")
    public void page_title_should_be(String expectedtitle) {
        LoginPage loginpage = ScenarioContext.getLoginPage();
        loginpage.getLoginPagetitle();
        System.out.println("Expected title is: "+expectedtitle);
    }

    @Then("Forgot your password link should be displayed")
    public void forgot_your_password_link_should_be_displayed() {
        LoginPage loginpage = ScenarioContext.getLoginPage();
        loginpage.isForgotpasswordLinkExists();
        Assert.assertTrue(loginpage.isForgotpasswordLinkExists());
    }

    @When("User enters username {string}")
    public void user_enters_username(String username) {
        LoginPage loginpage = ScenarioContext.getLoginPage();
        loginpage.enterUserName(username);
    }

    @When("User enters password  {string}")
    public void user_enters_password(String password) {
        LoginPage loginpage = ScenarioContext.getLoginPage();
        loginpage.enterpassword(password);
    }
    
    @When("User clicks on login button")
    public void user_clicks_on_login_button() {
        LoginPage loginpage = ScenarioContext.getLoginPage();
        loginpage.clickloginbutton();
    }

    @Then("User should be navigated to the home page")
    public void user_should_be_navigated_to_the_home_page() {

    }

}
