package PageObject;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import java.util.stream.Stream;

public class OrderStatusTest {
    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

    @ParameterizedTest
    @MethodSource("invalidOrderIds")
    public void testInvalidOrderId(String invalidId) throws Exception {
        WebDriver driver = extension.getDriver();

        var mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickOnOrderStatus();

        mainPage.typeOrderId(invalidId);

        StatusPage statusPage = mainPage.clickOnGoButton();
        statusPage.checkNotFoundMessage();
    }

    private static Stream<String> invalidOrderIds() {
        return Stream.of(
                "a123",    // Строка с буквами и цифрами
                "12 34"    // Номер с пробелом и т.д.
        );
    }
}
