package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SurveyPage;

public class SurveyPageTest extends TestBase {

    /*****Techical Section*****/

    private SurveyPage surveyPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        surveyPage = new SurveyPage(driver);
    }

    /*****Test Section*****/

    @Test
    public void surveyCompletionVerification() throws InterruptedException {

        surveyPage.clickSurveyButton();
        surveyPage.enterName();
        surveyPage.enterSurname();
        surveyPage.clickSexSurveyMan();
        surveyPage.clickAgeSurvey20To29();
        surveyPage.clickProductChoiceOther();
        surveyPage.enterProductOther();
        surveyPage.selectSportFromDropdownMenu();
        surveyPage.enterDate();
        surveyPage.selectBrand();
        surveyPage.enterComment();
        surveyPage.clickSendButton();
        Thread.sleep(5000);

        Assert.assertTrue(surveyPage.surveyCompletionPopupDisplayedCheck(), "Survey has not completed correctly. Wysłane dane : text not visible");
    }
}
