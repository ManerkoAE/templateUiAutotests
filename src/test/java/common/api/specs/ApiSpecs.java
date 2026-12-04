package common.api.specs;

import config.ApiConfig;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.Filter;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.ArrayList;
import java.util.List;

public final class ApiSpecs {

    private final List<Filter> FILTERS = createFilters();

    public RequestSpecification request() {
        return new RequestSpecBuilder()
                .setBaseUri(ApiConfig.INSTANCE.baseUrl())
                .setBasePath(ApiConfig.INSTANCE.basePageApi())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilters(FILTERS)
                .build();
    }

    private List<Filter> createFilters() {
        List<Filter> filters = new ArrayList<>();
        filters.add(new AllureRestAssured());
        if (ApiConfig.INSTANCE.apiLoggingEnabled()) {
            filters.add(new RequestLoggingFilter());
            filters.add(new ResponseLoggingFilter());
        }
        return filters;
    }
}
