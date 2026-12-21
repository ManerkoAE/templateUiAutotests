package test.api;

import common.api.steps.BankSteps;
import io.qameta.allure.Feature;
import test.BaseTest;

/**
 * Базовый класс API-тестов WireMock. Этот контур проверяет HTTP-контракт
 * независимо от PostgreSQL и Kafka; интеграционные проверки Sandbox отделены от него.
 */
@Feature("Bank")
public abstract class BaseApiTest extends BaseTest {
    protected BankSteps bankSteps = new BankSteps();
}
