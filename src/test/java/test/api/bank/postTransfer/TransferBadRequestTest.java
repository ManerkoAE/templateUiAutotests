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

import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("User")
@Story("Проверка некорректного перевода")
@Tag("api-tests")
@Tag("smoke")
public class TransferBadRequestTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("transfer-bad-request");

    @Tag("11")
    @Test
    @DisplayName("Некорректные данные перевода: {0} → 400")
    void AddNewTransferFail() {

        String fromUserId = "testuset123";
        String wrongRecipient = "testuser456";
        BigDecimal amount = BigDecimal.valueOf(
                ThreadLocalRandom.current().nextDouble(100, 1000000.0)
        ).setScale(1, RoundingMode.HALF_UP);
        boolean isAccountNumber = true;
        Response response = bankSteps.addNewTransfer(
                fromUserId,
                wrongRecipient,
                amount.doubleValue(),
                isAccountNumber);

        Allure.step("Проверить, что сервер вернул 400 Bad Request при некорректном получателе", () -> {
            assertThat(response.statusCode())
                    .withFailMessage("Некорректные данные при переводе средств %s. Ожидали %d, а получили %d.",
                            wrongRecipient,
                            HTTP_OK,
                            response.statusCode())
                    .isEqualTo(HTTP_BAD_REQUEST);
        });
    }
}


