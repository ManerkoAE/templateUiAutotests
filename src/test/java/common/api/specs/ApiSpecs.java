package common.api.specs;

import common.api.filters.SafeAllureFilter;
import config.ApiConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class ApiSpecs {

    public RequestSpecification request() {
        return new RequestSpecBuilder()
                .setBaseUri(ApiConfig.INSTANCE.baseUrl())
                .setBasePath(ApiConfig.INSTANCE.basePageApi())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new SafeAllureFilter())
                .build();
    }
}
