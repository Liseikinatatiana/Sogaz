package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

@Epic("Страхование")
@Feature("Путешествия за рубеж")
public class AbroadTest extends BaseTest{
    @Test
    @Story("Расчет страховки для путешественника")
    @Severity(SeverityLevel.NORMAL)
    @Description("Проверяем, что при выборе страны, вводе возраста и нажатии 'Рассчитать' появляется кнопка 'Продолжить'")
    public void InsuranceCalculationTravelTest(){
        sogazPage.open();
        sogazPage.clickTravelBtn();
        travelPage.clickAbroadBtn();
        abroadPage.clickCountry("ТУРЦИЯ");
        abroadPage.enterAge("40");
        abroadPage.clickCheckOutBtn();
        assertTrue(abroadPage.isContinueBtnDisplayed());
    }
}
