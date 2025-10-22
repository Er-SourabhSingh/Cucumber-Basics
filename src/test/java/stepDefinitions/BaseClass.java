package stepDefinitions;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import pageObjects.AdministrationPage;
import pageObjects.HeaderPage;
import pageObjects.LoginPage;

import java.util.Properties;

public class BaseClass {
    WebDriver driver;
    public LoginPage lp;
    public HeaderPage hp;
    public AdministrationPage ap;
    public static Logger logger;
    public Properties properties;

    public static String random(){
        return RandomStringUtils.randomAlphabetic(5);
    }
}
