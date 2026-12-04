package StepDefinations;

import com.pages.Actitimecountfeature;
import com.pages.LoginPage;

public class ScenarioContext {
    private static final ThreadLocal<LoginPage> loginPageHolder = new ThreadLocal<>();
    private static final ThreadLocal<Actitimecountfeature> actitimecountfeatureHolder = new ThreadLocal<>();

    public static void setLoginPage(LoginPage loginPage) {
        loginPageHolder.set(loginPage);
    }

    public static LoginPage getLoginPage() {
        return loginPageHolder.get();
    }

    public static void setActitimecountfeature(Actitimecountfeature actitimecountfeature) {
        actitimecountfeatureHolder.set(actitimecountfeature);
    }

    public static Actitimecountfeature getActitimecountfeature() {
        return actitimecountfeatureHolder.get();
    }

    public static void clear() {
        loginPageHolder.remove();
        actitimecountfeatureHolder.remove();
    }
    //Great progress! Login is now working (you can see "actiTIME - Login" printed). But there are new issues:
    //1.
    //Scenario 1 fails: Login.java has a null loginpage - different step classes don't share the same page object
    //2.
    //Scenario 2 fails: actual section list[] is empty, so the feature count is 0 instead of 7
    //The root cause is that Actitime and Login step definition classes are separate instances, so they can't share the loginpage object. Let me create a shared context holder:
    //Read (c:\Users\ppsam\AutomationCucumberFramework\src\test\java\StepDefinations\Login.java)
    //●
    //Let me create a shared context holder for page objects:
    //Create File (c:\Users\ppsam\AutomationCucumberFramework\src\test\java\StepDefinations\ScenarioContext.java)
    //●
    //Now update the Actitime class to use the context:
    //Edit File (c:\Users\ppsam\AutomationCucumberFramework\src\test\java\StepDefinations\Actitime.java)
    //●
    //Now update the other methods in Actitime to use the context:
    //Edit File (c:\Users\ppsam\AutomationCucumberFramework\src\test\java\StepDefinations\Actitime.java)
    //●
    //Now update the Login class to use the context:
    //Edit File (c:\Users\ppsam\AutomationCucumberFramework\src\test\java\StepDefinations\Login.java)
    //●
    //Thinking
    //Also add cleanup in the ApplicationHooks to clear the context after each scenario:
    //Read (c:\Users\ppsam\AutomationCucumberFramework\src\test\java\AppHoooks\ApplicationHooks.java)
    //●
//    Excellent progress! Scenario 1 now passes! ✅ But Scenario 2 still fails because the feature list is empty. The issue is that actual section list[] is empty, meaning getfeatureList() is returning 0 items instead of 7.
//    Let me check the page object to see how it retrieves features:
//    Search (**/Actitimecountfeature.java)
//●
//    Read (c:\Users\ppsam\AutomationCucumberFramework\src\main\java\com\pages\Actitimecountfeature.java)
//●
//    The issue is that the selector div#sideNavigationId span span might not be finding elements immediately after login. The page might need time to fully load. Let me add a wait and also add debugging. First, let me check if there are any wait utilities:
//    Search (**/Wait*.java)
//●
//    Search (**/LoginPage.java)
//●
//    Read (c:\Users\ppsam\AutomationCucumberFramework\src\main\java\com\pages\LoginPage.java)
//●
//    Thinking
//    I see the problem! The Actitimecountfeature object is created immediately after login, but the page elements might not be loaded yet. Let me add explicit waits to the page object:
//    Edit File (c:\Users\ppsam\AutomationCucumberFramework\src\main\java\com\pages\Actitimecountfeature.java)
//●
//    Perfect! Now let me verify the changes:
//    Read (c:\Users\ppsam\AutomationCucumberFramework\src\main\java\com\pages\Actitimecountfeature.java)
//●
//    Excellent! Now the code has explicit waits. Run your tests again - the waits will ensure the page elements are loaded before trying to access them. The 10-second timeout should give plenty of time for the features to load after login.
//    Key fix:
//            •
//    Added WebDriverWait to wait for elements to be present before retrieving them
//•
//    This prevents the race condition where the code tries to find elements before they're loaded on the page
//    Try running the tests now - both scenarios should pass! ✅
//    claude-haiku-4.5 • 9.1 Credits
//    //Thinking
    //Now add context cleanup to the hooks:
    //Edit File (c:\Users\ppsam\AutomationCucumberFramework\src\test\java\AppHoooks\ApplicationHooks.java)
    //●
    //Thinking
    //Now add cleanup at the end of the tearDown method:
    //Edit File (c:\Users\ppsam\AutomationCucumberFramework\src\test\java\AppHoooks\ApplicationHooks.java)
    //●
    //Perfect! Now verify all files are correct:
    //Read (path: "c:\Users\ppsam\AutomationCucumberFramework\src\test\java\StepDefinations\Actitime.java", view_range: "[1.0, 30.0]")
    //●
    //Read (path: "c:\Users\ppsam\AutomationCucumberFramework\src\test\java\StepDefinations\Login.java", view_range: "[1.0, 25.0]")
    //●
    //Excellent! All the context sharing is in place. Now run your tests again! The fixes include:
    //✅ ScenarioContext.java - Shared ThreadLocal storage for page objects across step definition classes
    // ✅ Actitime.java - Stores LoginPage and Actitimecountfeature in context
    // ✅ Login.java - Retrieves page objects from context instead of maintaining local instance
    // ✅ ApplicationHooks.java - Clears context after each scenario
    //Now the Login.user_gets_the_title_of_the_page() method will get the correct LoginPage instance from the context, and the Actitime steps will have access to the feature list. Run the tests and they should pass!
}
