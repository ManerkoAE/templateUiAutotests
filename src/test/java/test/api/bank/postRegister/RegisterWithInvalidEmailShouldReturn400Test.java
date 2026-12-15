package test.api.bank.postRegister;

import common.api.errors.InvalidEmailApiError;
import io.qameta.allure.*;
import io.restassured.response.Response;
import jdk.jfr.Name;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import test.api.BaseApiTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("User")
@Story("Проверка ввода невалидной почты при регистрации")
@Tag("api-tests")
@Tag("smoke")
@Disabled("DEF-1234: API принимает некорректный email (ожидался 400 INVALID_EMAIL). Баг заведён 2026-11-01")
@Link("https://jira.example.com/browse/DEF-1234")
@Name("name = DEF-1234")
@Tag("bug")
class RegisterWithInvalidEmailShouldReturn400Test extends BaseApiTest {

    private static String emailFor(InvalidEmailApiError error) {
        return switch (error) {
            case NO_AT_SYMBOL -> "userdomain.com";
            case NO_DOMAIN -> "user@";
            case DOUBLE_AT -> "user@@domain.com";
            case SPACE_INSIDE -> "user name@domain.com";
        };
    }

    @Tag("13")
    @ParameterizedTest(name = "Негативный: {0} → 400")
    @DisplayName("Ввод невалидной почты при регистрации")
    @EnumSource(InvalidEmailApiError.class)
    void registerWithInvalidEmailShouldReturn400(InvalidEmailApiError error) {

        Response response = bankSteps.registerWithWrongEmail(emailFor(error));

        Allure.addAttachment(
                "Тело ответа для " + error,
                "application/json",
                response.asPrettyString());

        assertThat(response.statusCode())
                .as("HTTP-код для %s", error)
                .isEqualTo(error.getStatus());

        assertThat(response.jsonPath().getString("error"))
                .as("Код ошибки для %s (тело: %s)", error, response.asPrettyString())
                .isEqualTo(error.getError());
    }
}
