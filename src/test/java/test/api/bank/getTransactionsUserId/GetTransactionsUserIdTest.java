package test.api.bank.getTransactionsUserId;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.models.responses.bank.BankTransfer;
import common.api.support.BankWireMock;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import test.api.BaseApiTest;

import java.util.List;

import static java.net.HttpURLConnection.HTTP_OK;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("User")
@Story("Проверка списка транзакций пользователя")
@Tag("api-tests")
@Tag("smoke")
public class GetTransactionsUserIdTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("transactions-success");

    @Tag("6")
    @Test
    @DisplayName("GET /api/bank/transactions/{userId} — возвращает список транзакций пользователя")
    void getTransactionsByUserId() {

        String userId = "Lorem";
        Response response = bankSteps.getTransactions(userId);

        Allure.step("Проверить список транзакций пользователя", () -> {
            assertThat(response.statusCode())
                    .withFailMessage("Пользователь с таким ID не существует.")
                    .isEqualTo(HTTP_OK);
        });

        List<BankTransfer> transactions = response.jsonPath().getList("", BankTransfer.class);

        SoftAssertions.assertSoftly(softly -> {
            Allure.step("Проверить наличие транзакций и их корректное отображение", () -> {
                softly.assertThat(transactions)
                        .withFailMessage("Список транзакций пуст")
                        .isNotEmpty();
                softly.assertThat(transactions).allSatisfy(t -> {
                    softly.assertThat(t.getId())
                            .withFailMessage("Id некорректный либо отсутствует")
                            .isNotBlank();
                    softly.assertThat(t.getType())
                            .withFailMessage("Неправильный тип заявки")
                            .isNotBlank();
                    softly.assertThat(t.getAmount())
                            .withFailMessage("Сумма введена неверно")
                            .isNotNull();
                });
            });
        });
    }
}
