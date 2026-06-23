package tests;

import enums.PageTitle;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class TravelTest extends BaseTest{
    @Test
    public void  CheckAdroad(){
        sogazPage.open();
        sogazPage.clickTravelBtn();
        travelPage.clickAbroadBtn();
        assertEquals(abroadPage.getTitle(), PageTitle.ABROAD.getDisplayName());
    }
}
