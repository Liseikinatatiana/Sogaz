package tests;

import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

public class AbroadTest extends BaseTest{
    @Test
    public void InsuranceCalculationTravelTest(){
        sogazPage.open();
        sogazPage.clickTravelBtn();
        travelPage.clickAbroadBtn();
        abroadPage.clickTurkeyBtn();
        abroadPage.enterAge("40");
        abroadPage.clickCheckOutBtn();
        assertTrue(abroadPage.isContinueBtnDisplayed());
    }
}
