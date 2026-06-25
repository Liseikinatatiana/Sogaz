package tests;

import enums.PageTitle;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

@Epic("Страхование")
@Feature("Путешествие")
public class TravelTest extends BaseTest {
    @Test
    @Story("Проверка заголовка страницы 'За рубеж'")
    @Severity(SeverityLevel.NORMAL)
    @Description("Проверяем, что после перехода в раздел 'Путешествия' -> 'За рубеж' отображается правильный заголовок")
    public void CheckAbroad() {
        sogazPage.open();
        sogazPage.clickTravelBtn();
        travelPage.clickAbroadBtn();
        assertEquals(abroadPage.getTitle(), PageTitle.ABROAD.getDisplayName());
    }
}
