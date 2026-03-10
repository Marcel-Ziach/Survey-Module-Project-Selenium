package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SurveyPage {

    /*****Configuration Section*****/

    private WebDriver driver;

    public SurveyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    private static final String surveyName = PropertiesReader.read("surveyName");
    private static final String surveySurname = PropertiesReader.read("surveySurname");
    private static final String surveyProduct = PropertiesReader.read("surveyProduct");
    private static final String surveySport = PropertiesReader.read("surveySport");
    private static final String surveyDate = PropertiesReader.read("surveyDate");
    private static final String surveyBrand = PropertiesReader.read("surveyBrand");
    private static final String surveyComment = PropertiesReader.read("surveyComment");

    /*****Web-element Repository*****/

    @FindBy(xpath = "//a[contains(text(),'Ankieta')]")
    private WebElement surveyButton;

    @FindBy(id = "Imię")
    private WebElement nameInput;

    @FindBy(id = "Nazwisk")
    private WebElement surnameInput;

    @FindBy(xpath = "//input[@name='KobietaCzyMezczyzna' and @value='Mężczyzna']")
    private WebElement sexSurveyMan;

    @FindBy(xpath = "//input[@name='przedzialWieku' and @value='20-29']")
    private WebElement ageSurvey20To29;

    @FindBy(xpath = "//input[@name='Muzyka' and @value='Inna']")
    private WebElement productChoiceOther;

    @FindBy(xpath = "//input[@name='Produkt' and @type='text']")
    private WebElement productChoiceOtherInput;

    @FindBy(className = "moj-select")
    private WebElement sportDropdownMenu;

    @FindBy(className = "form-control")
    private WebElement dateInput;

    @FindBy(id = "Marki")
    private WebElement brandSelect;

    @FindBy(id = "Komentarz")
    private WebElement commentInput;

    @FindBy(id = "Wyslij")
    private WebElement sendButton;

    /*****Operations on Web-elements*****/

    public void clickSurveyButton() { surveyButton.click(); }

    public void enterName() {
        nameInput.clear();
        nameInput.sendKeys(surveyName);
    }

    public void enterSurname() {
        surnameInput.clear();
        surnameInput.sendKeys(surveySurname);
    }

    public void clickSexSurveyMan() { sexSurveyMan.click(); }

    public void clickAgeSurvey20To29() { ageSurvey20To29.click(); }

    public void clickProductChoiceOther() { productChoiceOther.click(); }

    public void enterProductOther() {
        productChoiceOtherInput.clear();
        productChoiceOtherInput.sendKeys(surveyProduct);
    }

    public void selectSportFromDropdownMenu() {
        Select select = new Select(sportDropdownMenu);
        select.selectByValue(surveySport);
    }

    public void enterDate() {
        dateInput.clear();
        dateInput.sendKeys(surveyDate);
    }

    public void selectBrand() {
        Select select = new Select(brandSelect);
        select.deselectAll();
        select.selectByValue(surveyBrand);
    }

    public void enterComment() {
        commentInput.clear();
        commentInput.sendKeys(surveyComment);
    }

    public void clickSendButton() { sendButton.click(); }

    public boolean surveyCompletionPopupDisplayedCheck() {

        boolean status = false;

        if(driver.getPageSource().contains("Wysłane dane :")) {
            status = true;
        }
        return status;
    }

}
