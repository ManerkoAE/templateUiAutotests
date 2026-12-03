package common.api.steps;

import common.db.DatabaseConnection;
import common.db.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import java.sql.Connection;
import java.sql.SQLException;
import config.DatabaseConfig;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Базовый класс для API-тестов с автоматическим поднятием PostgreSQL через Testcontainers.
 * <p>
 * Наследуйте тестовые классы от этого класса, чтобы автоматически получить:
 * <ul>
 *   <li>Контейнер PostgreSQL (postgres:16-alpine), запускаемый перед классом тестов;</li>
 *   <li>Применение Flyway-миграций из {@code classpath:db/migration};</li>
 *   <li>Гарантированное наличие статического пользователя {@code testuser} перед каждым тестом;</li>
 *   <li>Проверку доступности БД.</li>
 * </ul>
 */
@Slf4j
@Testcontainers
public abstract class ApiBaseTest {

    /**
     * Контейнер PostgreSQL. Запускается автоматически перед тестами этого класса.
     * <p>
     * Используется фиксированное имя БД {@code sandbox}, пользователь {@code sandbox}, пароль {@code sandbox}.
     */
    @Container
    protected static final PostgreSQLContainer<?> POSTGRES =
            new PostgreSQLContainer<>("postgres:16-alpine")
                    .withDatabaseName("sandbox")
                    .withUsername("sandbox")
                    .withPassword("sandbox");

    private static final UserRepository USER_REPOSITORY = new UserRepository();

    /**
     * Применяет миграции Flyway перед первым тестом класса.
     * Переопределяет системные свойства для подключения к контейнеру, чтобы {@link DatabaseConfig}
     * и {@link DatabaseConnection} использовали эти значения.
     */
    @BeforeAll
    static void migrateDatabase() {
        System.setProperty("db.url", POSTGRES.getJdbcUrl());
        System.setProperty("db.user", POSTGRES.getUsername());
        System.setProperty("db.password", POSTGRES.getPassword());

        int applied = Flyway.configure()
                .dataSource(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword())
                .locations("classpath:db/migration")
                .load()
                .migrate()
                .migrationsExecuted;

        log.info("Flyway: применено миграций — {}", applied);
    }

    @BeforeEach
    void ensureStaticUser() {
        USER_REPOSITORY.ensureStaticUser();
    }

    @Test
    @DisplayName("Проверка доступности базы данных")
    void databaseIsReachable() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection()) {
            assertThat(connection.isValid(2))
                    .as("Подключение к тестовой БД должно быть валидным")
                    .isTrue();
        }
    }
}
