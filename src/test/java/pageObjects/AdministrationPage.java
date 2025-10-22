package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


public class AdministrationPage {

    WebDriver driver;
    WebDriverWait wait;


    public AdministrationPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }




    By lnkProject = By.xpath("//a[@class='icon icon-projects projects']");

    By lnkUsers = By.xpath("//a[@class='icon icon-user users']");

    By lnkRolesAndPermission = By.xpath("//a[@class='icon icon-roles roles']");

    By lnkPlugins = By.xpath("//a[@class='icon icon-plugins plugins']");



    public void clickOnProjects() {
        /*this.lnkProject.click();*/
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.lnkProject));
        element.click();
    }

    public void clickOnUsers() {
        /*this.lnkUsers.click();*/
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.lnkUsers));
        element.click();
    }

    public void clickOnRolesAndPermissions() {
        /*this.lnkRolesAndPermission.click();*/
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.lnkRolesAndPermission));
        element.click();
    }

    public void clickOnPlugins() {
        /*this.lnkPlugins.click();*/
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.lnkPlugins));
        element.click();
    }

    By btnNewUser = By.xpath("//a[@class='icon icon-add']");

    By searchUser = By.xpath("//input[@id='name']");


    By btnApply = By.xpath("//input[@value='Apply']");

    By btnClear = By.xpath("//a[@class='icon icon-reload']");

    By userPagination = By.xpath("//span[@class='items']");


    public void clickOnAddUserBtn() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.btnNewUser));
        element.click();
    }

    public void setSearchUser(String userName) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.searchUser));
        element.sendKeys(userName);
    }

    public void clickOnApplyBtn() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.btnApply));
        element.click();
    }

    public void clickOnClearBtn() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.btnClear));
        element.click();
    }


    public List<String> getUserList() {
        List<String> users = new ArrayList<>();
        while (true) {
            List<WebElement> listUsers = driver.findElements(
                    By.xpath("//table[@class='list users']//tr[@class='user active']//td[@class='username']//a"));
            String pagination = driver.findElement(this.userPagination).getText();
            pagination = pagination.replace("(","").replace(")","");
            String []parts = pagination.split("/");
            String range = parts[0];
            String total = parts[1];

            String []rangeParts = range.split("-");

            int end = Integer.parseInt(rangeParts[1].trim());
            int totalItems = Integer.parseInt(total.trim());

            for (WebElement u : listUsers) {
                users.add(u.getText());
            }
            if(end>=totalItems)
                break;

            driver.findElement(By.partialLinkText("Next")).click();
        }
        return users;
    }

    public List<String> getUserEmailList() {
        List<String> users = new ArrayList<>();
        while (true) {
            List<WebElement> listUsers = driver.findElements(
                    By.xpath("//table[@class='list users']//tr[@class='user active']//td[@class='email']//a"));
            String pagination = driver.findElement(this.userPagination).getText();
            pagination = pagination.replace("(","").replace(")","");
            String []parts = pagination.split("/");
            String range = parts[0];
            String total = parts[1];

            String []rangeParts = range.split("-");

            int end = Integer.parseInt(rangeParts[1].trim());
            int totalItems = Integer.parseInt(total.trim());

            for (WebElement u : listUsers) {
                users.add(u.getText());
            }
            if(end>=totalItems)
                break;

            driver.findElement(By.partialLinkText("Next")).click();
        }
        return users;
    }

    By txtUserLoginName = By.xpath("//input[@id='user_login']");

    By txtUserFirstName = By.xpath("//input[@id='user_firstname']");

    By txtUserLastName = By.xpath("//input[@id='user_lastname']");

    By txtUserEmail = By.xpath("//input[@id='user_mail']");

    By txtUserPassword = By.xpath("//input[@id='user_password']");

    By txtConfirmationPassword = By.xpath("//input[@id='user_password_confirmation']");

    By btnCreate = By.xpath("//input[@name='commit']");

    By lnkUsersPage = By.xpath("//h2[1]//a[1]");

    By successMsg = By.xpath("//div[@id='flash_notice']");



    public void setTxtUserLoginName(String txtUserLoginName) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.txtUserLoginName));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",element);
        element.clear();
        element.sendKeys(txtUserLoginName);
    }

    public void setTxtUserFirstName(String txtUserFirstName) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.txtUserFirstName));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.clear();
        element.sendKeys(txtUserFirstName);
    }

    public void setTxtUserLastName(String txtUserLastName) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.txtUserLastName));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.clear();
        element.sendKeys(txtUserLastName);
    }

    public void setTxtUserEmail(String txtUserEmail) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.txtUserEmail));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.clear();
        element.sendKeys(txtUserEmail);
    }

    public void setTxtUserPassword(String txtUserPassword) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.txtUserPassword));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.clear();
        element.sendKeys(txtUserPassword);
    }

    public void setTxtConfirmationPassword(String txtConfirmationPassword) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.txtConfirmationPassword));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.clear();
        element.sendKeys(txtConfirmationPassword);
    }

    public void clickOnCreate() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.btnCreate));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    public void clickOnUsersPage() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.lnkUsersPage));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    public String getSuccessMessage() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(this.successMsg));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        return element.getText();
    }







}
