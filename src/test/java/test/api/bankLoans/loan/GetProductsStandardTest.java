package test.api.bankLoans.loan;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.support.BankWireMock;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import test.api.BaseApiTest;

import static java.net.HttpURLConnection.HTTP_OK;
import static org.assertj.core.api.Assertions.assertThat;

public class GetProductsStandardTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("standard_loan_product-success");

    @Test
    @DisplayName("GET /api/bank/loan-products/standard Получить стандартный кредитный продукт")
    void getStandardLoanProduct() {
        Response productResponse = bankSteps.getStandardLoanProduct();
        Allure.step("Проверить статус код ответа", () -> {
            assertThat(productResponse.statusCode()).isEqualTo(HTTP_OK);
        });
    }
}
