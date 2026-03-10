package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    /*****Configuration Section*****/

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    private static final String usernameOrEmail = PropertiesReader.read("usernameOrEmail");
    private static final String password = PropertiesReader.read("password");

    /*****Web-element Repository*****/

    @FindBy(xpath = "//a[contains(text(),'Moje konto')]")
    private WebElement myAccountButton;

    @FindBy(id = "username")
    private WebElement usernameOrEmailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(name = "login")
    private WebElement loginButton;

    /*****Operations on Web-elements*****/

    public void clickMyAccountButton() { myAccountButton.click(); }

    public void enterUsernameOrEmail() {
        usernameOrEmailInput.clear();
        usernameOrEmailInput.sendKeys(usernameOrEmail);
    }

    public void enterPassword() {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public boolean logoutButtonDisplayedCheck() {

        boolean status = false;

        if(driver.getPageSource().contains("Log out")) {
            status = true;
        }
        return status;
    }
}
