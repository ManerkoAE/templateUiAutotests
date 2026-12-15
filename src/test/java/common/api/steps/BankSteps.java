package common.api.steps;

import common.api.endpoints.Endpoint;
import common.api.models.requests.bank.BankLoginRequest;
import common.api.models.requests.bank.BankRegisterRequest;
import common.api.models.requests.bank.BankTransferRequest;
import common.api.specs.ApiSpecs;
import common.utils.TestData;
import config.TestConfig;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import io.qameta.allure.model.Parameter;
import io.restassured.response.Response;

import java.util.Locale;

import static io.restassured.RestAssured.given;

public class BankSteps {

    private final ApiSpecs apiSpecs = new ApiSpecs();

    @Step("Вызов метода /login")
    public Response login(
            @Param(mode = Parameter.Mode.MASKED) String username,
            @Param(mode = Parameter.Mode.MASKED) String password) {
        BankLoginRequest body = BankLoginRequest.builder()
                .userName(username)
                .password(password)
                .build();
        return given()
                .spec(apiSpecs.request())
                .body(body)
                .when()
                .post(Endpoint.LOGIN.path());
    }

    @Step("Вызов метода /user/{id}")
    public Response getUserById(String id) {
        return given()
                .spec(apiSpecs.request())
                .pathParam("id", id)
                .when()
                .get(Endpoint.USER.path())
                .then()
                .extract().response();
    }

    @Step("Регистрация нового пользователя {0}")
    public Response registerNewUser() {
        BankRegisterRequest body = BankRegisterRequest.builder()
                .userName(TestData.randomLogin())
                .password(TestData.randomPassword())
                .firstName(TestData.randomFirstName())
                .lastName(TestData.randomLastName())
                .email(TestData.toAsciiLatin(TestData.duplicateRandomFirstName()).toLowerCase(Locale.ROOT)
                        + "." + TestData.toAsciiLatin(TestData.duplicateRandomLastName()).toLowerCase(Locale.ROOT)
                        + "@mail.ru")
                .build();
        return given()
                .spec(apiSpecs.request())
                .body(body)
                .when()
                .post(Endpoint.REGISTER.path())
                .then()
                .extract().response();
    }

    @Step("Регистрация с некорректным email: {0}")
    public Response registerWithWrongEmail(String email) {
        BankRegisterRequest body = BankRegisterRequest.builder()
                .userName(TestData.randomLogin())
                .password(TestData.randomPassword())
                .firstName(TestData.randomFirstName())
                .lastName(TestData.randomLastName())
                .email(email)
                .build();
        return given()
                .spec(apiSpecs.request())
                .body(body)
                .when()
                .post(Endpoint.REGISTER.path())
                .then()
                .extract().response();
    }

    @Step("Регистрация  невалидными данными")
    public Response registerWithWrongCredentials() {
        BankRegisterRequest body = BankRegisterRequest.builder()
                .userName(TestConfig.INSTANCE.bankLogin())
                .password(TestData.randomPassword())
                .firstName(TestData.randomFirstName())
                .lastName(TestData.randomLastName())
                .email(TestData.toAsciiLatin(TestData.duplicateRandomFirstName()).toLowerCase(Locale.ROOT)
                        + "." + TestData.toAsciiLatin(TestData.duplicateRandomLastName()).toLowerCase(Locale.ROOT)
                        + "@mail.ru")
                .build();
        return given()
                .spec(apiSpecs.request())
                .body(body)
                .when()
                .post(Endpoint.REGISTER.path())
                .then()
                .extract().response();
    }

    @Step("Вызов метода GET /api/bank/status")
    public Response getBankStatus() {
        return given()
                .spec(apiSpecs.request())
                .when()
                .get(Endpoint.STATUS.path())
                .then()
                .extract().response();
    }

    @Step("Вызов метода GET /api/bank/search?q={query}")
    public Response getSearchResults(String query) {
        return given()
                .spec(apiSpecs.request())
                .queryParam("q", query)
                .when()
                .get(Endpoint.SEARCH.path())
                .then()
                .extract().response();
    }

    @Step("Вызов метода GET /api/bank/transactions/{userId}")
    public Response getTransactions(String userId) {
        return given()
                .spec(apiSpecs.request())
                .pathParam("userId", userId)
                .when()
                .get(Endpoint.TRANSACTIONS.path())
                .then()
                .extract().response();
    }

    @Step("Создание нового перевода")
    public Response addNewTransfer(String fromUserId, String recipient, Double amount, boolean isAccountNumber) {
        BankTransferRequest body = BankTransferRequest.builder()
                .fromUserId(fromUserId)
                .recipient(recipient)
                .amount(amount)
                .isAccountNumber(isAccountNumber)
                .build();
        return given()
                .spec(apiSpecs.request())
                .body(body)
                .when()
                .post(Endpoint.TRANSFER.path())
                .then()
                .extract().response();
    }

    @Step("Вызов метода GET /api/bank/loan-products/standard")
    public Response getStandardLoanProduct() {
        return given()
                .spec(apiSpecs.request())
                .when()
                .get(Endpoint.STANDARD_LOAN_PRODUCT.path())
                .then()
                .extract().response();
    }
}
