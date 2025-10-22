package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import io.cucumber.java.Before;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import pageObjects.AdministrationPage;
import pageObjects.HeaderPage;
import pageObjects.LoginPage;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Steps extends BaseClass{

    @Before
    public void setup() throws IOException {
        properties = new Properties();
        FileInputStream file = new FileInputStream("config.properties");
        properties.load(file);

        logger = Logger.getLogger("Redmine");
        PropertyConfigurator.configure("log4j.properties"); // added logger

            switch (properties.getProperty("browser").toLowerCase()) {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    //chromeOptions.addArguments("--headless");//Enable headless mode
                    //chromeOptions.addArguments("--window-size=1980,1080");//Set Screen Size
                    //chromeOptions.addArguments("--disable-gpu");//Disable GPU acceleration (some time needed for headless)
                    chromeOptions.setExperimentalOption("prefs", Map.of(
                            "credentials_enable_service", false,
                            "profile.password_manager_enabled", false
                    ));

                    // Prevent browser automation detection
                    chromeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                    chromeOptions.setExperimentalOption("useAutomationExtension", false);

                    // Disable annoying UI popups
                    chromeOptions.addArguments("--disable-notifications");
                    chromeOptions.addArguments("--disable-features=AutofillServerCommunication");
                    chromeOptions.addArguments("--disable-save-password-bubble");
                    chromeOptions.addArguments("--disable-sync");

                    // Run in incognito to avoid cached login/profile warnings
                    chromeOptions.addArguments("--incognito");

                    System.setProperty("webdriver.chrome.driver",properties.getProperty("chromePath"));
                    driver = new ChromeDriver(chromeOptions);
                    break;
                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    //edgeOptions.addArguments("--headless"); // Run in headless mode
                    //edgeOptions.addArguments("--disable-gpu"); // Disable GPU for better performance
                    edgeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                    edgeOptions.setExperimentalOption("useAutomationExtension", false);
                    System.setProperty("webdriver.gecko.driver", properties.getProperty("iePath"));
                    driver = new EdgeDriver(edgeOptions);
                    break;
                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    //firefoxOptions.addArguments("--headless");// Run in headless mode
                    //firefoxOptions.addArguments("--disable-gpu"); // Disable GPU for better performance
                    firefoxOptions.addPreference("dom.webdriver.enabled", false);
                    firefoxOptions.addPreference("useAutomationExtension", false);
                    //System.setProperty("webdriver.gecko.driver", properties.getProperty("firefoxPath"));
                    driver = new FirefoxDriver(firefoxOptions);
                    break;
                default:
                    System.out.println("invalid browser");
                    return;
            }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Given("User launch browser")
    public void user_launch_browser() {


        logger.info("**** launching browser ****");
        lp = new LoginPage(driver);
        hp = new HeaderPage(driver);
        ap = new AdministrationPage(driver);
    }
    @When("User Opens URL {string}")
    public void user_opens_url(String url) {
        logger.info("**** opening url ****");
        driver.get(url);
        driver.manage().window().maximize();
    }
    @And("User Enters Email as {string} and Password as {string}")
    public void user_enters_email_as_and_password_as(String email, String password) {
        logger.info("**** Providing logging detail ****");
        lp.setTxtUserName(email);
        lp.setTxtUserPassword(password);

    }
    @And("Click On Login")
    public void click_on_login() {
        logger.info("**** Click on logging ****");
        lp.clickLoginBtn();

    }
    @Then("Page Title should be {string}")
    public void page_title_should_be(String title) {
        if(driver.getPageSource().contains("Invalid user or password")){
            driver.close();
            logger.info("**** Login Failed ****");
            Assert.assertTrue(false);
        }else{
            logger.info("**** Login passed ****");
            Assert.assertEquals(title, driver.getTitle());
        }
    }
    @When("User click on Log out link")
    public void user_click_on_log_out_link() {
        logger.info("**** Click on logout ****");
        hp.clickOnLogout();
    }
    @Then("close browser")
    public void close_browser() {
        logger.info("**** Closing browser ****");
        driver.quit();
    }


    //Users feature step definition
    @Then("User can view Home Page")
    public void user_can_view_home_page() {
        Assert.assertEquals("Redmine", hp.getTitle());
    }


    @When("User click on Administration")
    public void user_click_on_administration() {
        logger.info("**** Click on Administration ****");
        hp.clickOnAdministrator();
    }
    @And("Click on User")
    public void click_on_user() {
        logger.info("**** Click on users ****");
        ap.clickOnUsers();
    }
    @And("Click on Add New User")
    public void click_on_add_new_user() {
        logger.info("**** Click on Add user btn ****");
        ap.clickOnAddUserBtn();
    }
    @Then("Admin can view Add new User Page")
    public void admin_can_view_add_new_user_page() {
        Assert.assertEquals("New user - Users - Redmine", hp.getTitle());
    }
    static String userName;
    @When("Admin Enter User Information")
    public void admin_enter_user_information() {
        logger.info("**** Adding user details ****");
        userName = random();
        ap.setTxtUserLoginName(userName+"."+ userName);
        ap.setTxtUserFirstName(userName);
        ap.setTxtUserLastName(userName);
        ap.setTxtUserEmail(userName+"@gmail.com");
        ap.setTxtUserPassword("12345678");
        ap.setTxtConfirmationPassword("12345678");

    }
    @And("Click on Save Button")
    public void click_on_save_button() {
        logger.info("**** Click on Create Btn ****");
        ap.clickOnCreate();
    }
    @Then("Admin can view confirmation message {string}")
    public void admin_can_view_confirmation_message(String message) {
        Assert.assertTrue(ap.getSuccessMessage().contains(message));
    }

    //user search step definitions
    @When("Enter User Email ID")
    public void enter_user_email_id() {
        logger.info("**** Searching user by email ****");
        ap.setSearchUser(userName+"@gmail.com");
    }
    @And("Click on Apply Button")
    public void click_on_apply_button() {
        logger.info("**** Click on Apply Btn ****");
        ap.clickOnApplyBtn();
    }
    @Then("User should found email in the search table")
    public void user_should_found_email_in_the_search_table() {
        List<String> actualEmails = ap.getUserEmailList();
        if(actualEmails.size() > 1){
            Assert.fail();
        }
        Assert.assertTrue(actualEmails.contains(userName+"@gmail.com"));
    }

}
