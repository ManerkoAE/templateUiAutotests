# templateUiAutotests

Портфолио проекта по автоматизации тестирования на Java 21, Maven и JUnit 5. В проекте собраны UI-тесты на Selenium, API-тесты на Rest Assured и интеграционные тесты работы с базой данных на Testcontainers. Для тестовых отчетов используется Allure.

## Стек

- Java 21, Maven
- JUnit 5
- Selenium WebDriver и Allure
- Rest Assured и WireMock для API
- Testcontainers, PostgreSQL и Flyway для интеграционных тестов БД

## Запуск локально

Запуск всех обычных тестов:

```bash
mvn clean test
```

Запуск отдельного блока по JUnit-тегу:

```bash
mvn clean test -Dgroups=selenium-tests
mvn clean test -Dgroups=api-tests
```

Интеграционные тесты БД используют Maven Failsafe и Testcontainers; для запуска требуется установленный и работающий Docker:

```bash
mvn clean verify -Ddb.url=jdbc:postgresql://localhost:5432/sandbox -Ddb.user=sandbox -Ddb.password=sandbox
```

Сгенерировать Allure-отчет после выполнения тестов:

```bash
mvn allure:report
```

HTML-отчет будет создан в `target/site/allure-maven-plugin/index.html`. Для открытия локально можно выполнить `mvn allure:serve`.

## Запуск в GitHub Actions

Вкладка **Actions** содержит независимые workflow **Selenium Tests** и **API Tests**. Выберите нужный workflow, нажмите **Run workflow** и запустите его. Каждый workflow также запускается на push и pull request в `main`.

- Selenium workflow выбирает тесты с `@Tag("selenium-tests")`.
- API workflow выбирает тесты с `@Tag("api-tests")`.

После завершения откройте запуск workflow и скачайте артефакт `selenium-allure-report` или `api-allure-report`. Внутри находится готовый HTML-отчет Allure (`index.html`). GitHub Actions сохраняет отчет как артефакт; его можно скачать и открыть в браузере.

Отчеты JUnit также сохраняются в `target/surefire-reports/`.
