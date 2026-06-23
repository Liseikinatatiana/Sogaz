package tests;

import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class TravelTest extends BaseTest{
    @Test
    public void  CheckAdroad(){
        sogazPage.open();
        sogazPage.clickTravelBtn();
        travelPage.clickAbroadBtn();
        assertEquals(abroadPage.getTitle(), "Туристическая страховка за рубеж");
    }
}
