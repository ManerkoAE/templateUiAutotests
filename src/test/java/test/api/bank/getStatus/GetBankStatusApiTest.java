package test.api.bank.getStatus;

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

import static java.net.HttpURLConnection.HTTP_OK;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Status")
@Story("Проверка статуса работы системы банка")
@Tag("api-tests")
@Tag("smoke")
public class GetBankStatusApiTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("status-success");

    @Tag("1")
    @Test
    @DisplayName("GET /api/bank/status Получить статус системы банка")
    void getBankStatus() {
        Response bankResponse = bankSteps.getBankStatus();
        Allure.step("Проверить статус код ответа", () -> {
            assertThat(bankResponse.statusCode())
                    .withFailMessage("Ожидали %d, а получили %d", HTTP_OK, bankResponse.getStatusCode())
                    .isEqualTo(HTTP_OK);
        });
    }
}
