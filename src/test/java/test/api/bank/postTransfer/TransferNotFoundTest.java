package test.api.bank.postTransfer;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.support.BankWireMock;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import test.api.BaseApiTest;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.ThreadLocalRandom;

import static java.net.HttpURLConnection.HTTP_NOT_FOUND;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("User")
@Story("Перевод не найден")
@Tag("api-tests")
@Tag("smoke")
public class TransferNotFoundTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("transfer-not-found");

    @Tag("12")
    @Test
    @DisplayName("Перевод не найден: {0} → 404")
    void AddNewTransferSuccess() {

        String fromUserId = "testuset123";
        String recipient = "testuser456";
        BigDecimal amount = BigDecimal.valueOf(
                ThreadLocalRandom.current().nextDouble(100, 1000000.0)
        ).setScale(1, RoundingMode.HALF_UP);
        boolean isAccountNumber = true;
        Response response = bankSteps.addNewTransfer(
                fromUserId,
                recipient,
                amount.doubleValue(),
                isAccountNumber);

        Allure.step("Проверить, что искомый перевод не найден(404)", () -> {
            assertThat(response.statusCode())
                    .withFailMessage("Перевод не найден. Ожидали %d, а получили %d.",
                            HTTP_OK, response.statusCode())
                    .isEqualTo(HTTP_NOT_FOUND);
        });
    }
}
