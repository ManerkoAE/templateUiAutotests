package test.api.bank.getUserId;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.models.responses.bank.BankUser;
import common.api.support.BankWireMock;
import config.TestConfig;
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

import static java.net.HttpURLConnection.HTTP_OK;

@Epic("Bank")
@Feature("User")
@Tag("smoke")
@Tag("api-tests")
@Story("Проверка наличия пользователя по ID")
public class TakeUserIdTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("user-success");

    @Tag("4")
    @Test
    @DisplayName("GET /user/{id} возвращает того же пользователя, что и login")
    void getUserByIdReturnsSameUserAsLogin() {

        BankUser fromLogin = bankSteps.login(TestConfig.INSTANCE.bankLogin(), TestConfig.INSTANCE.bankPassword())
                .as(BankUser.class);
        Response userResponse = bankSteps.getUserById(fromLogin.getId());
        BankUser fromGet = userResponse.as(BankUser.class);

        SoftAssertions.assertSoftly(softly -> {
            Allure.step("Проверить наличие пользователя по ID", () -> {
                softly.assertThat(userResponse.statusCode())
                        .withFailMessage("Некорректно введенны данные. Ожидали  %d, а получили %d ", HTTP_OK, userResponse.statusCode())
                        .isEqualTo(HTTP_OK);
                softly.assertThat(fromGet)
                        .usingRecursiveComparison()
                        .ignoringFields("createdAt")
                        .withFailMessage("Введены некорректные данные")
                        .isEqualTo(fromLogin);
            });
        });
    }
}
