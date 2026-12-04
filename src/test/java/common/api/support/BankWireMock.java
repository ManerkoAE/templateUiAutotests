package common.api.support;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import test.api.BaseApiTest;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

public final class BankWireMock extends BaseApiTest {

    private static final int STUB_PORT = 3002;

    public static WireMockExtension stub(final String scenarioFolder) {
        return stub(scenarioFolder, false);
    }

    public static WireMockExtension stub(final String scenarioFolder, final boolean globalTemplating) {
        return WireMockExtension.newInstance()
                .options(wireMockConfig()
                        .port(STUB_PORT)
                        .usingFilesUnderClasspath("scenarios/" + scenarioFolder)
                        .globalTemplating(globalTemplating))
                .build();
    }
}
