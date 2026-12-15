package config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.ConfigFactory;

@Config.Sources("classpath:config.properties")
public interface ApiConfig extends Config {

    ApiConfig INSTANCE = ConfigFactory.create(ApiConfig.class, System.getProperties());

    @Key("base.url")
    String baseUrl();

    @Key("base.page.api")
    String basePageApi();

    @Key("api.logging.enabled")
    @Config.DefaultValue("false")
    boolean apiLoggingEnabled();
}
