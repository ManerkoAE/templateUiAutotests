package common.core;

import config.TestConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;


@Slf4j
public final class AllureResultsCleaner {

    private static final String RESULTS_DIR_PROPERTY = "allure.results.directory";
    private static final String DEFAULT_RESULTS_DIR = "target/allure-results";
    private static final AtomicBoolean CLEANED = new AtomicBoolean();

    private AllureResultsCleaner() {
    }

    public static void cleanOnce() {
        if (!TestConfig.INSTANCE.clearReportDir()) {
            return;
        }
        if (!CLEANED.compareAndSet(false, true)) {
            return;
        }

        String path = System.getProperty(RESULTS_DIR_PROPERTY, DEFAULT_RESULTS_DIR);
        try {
            FileUtils.deleteDirectory(new File(path));
            log.info("Каталог результатов Allure очищен: {}", path);
        } catch (IOException e) {
            log.warn("Не удалось очистить каталог результатов Allure: {}", path, e);
        }
    }
}
