package dev.clutcher.security.starter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.bind.Bindable;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.boot.context.properties.source.MapConfigurationPropertySource;

import java.util.List;
import java.util.Map;

class SecurityExceptionHandlerPropertiesTest {

    @Test
    void shouldKeepDefaultHandlerEnabledWhenOnlyItsUrlsAreSet() {
        // given
        Map<String, String> applicationProperties = Map.of("dev.clutcher.security.handlers.default.urls", "/api/**");

        // when
        SecurityExceptionHandlerProperties.HandlerConfig handler = bind(applicationProperties).getHandlers().get("default");

        // then
        Assertions.assertTrue(handler.isEnabled());
        Assertions.assertEquals(List.of("/api/**"), handler.getUrls());
        Assertions.assertEquals(100, handler.getOrder());
    }

    @Test
    void shouldKeepGraphqlHandlerOrderWhenOnlyItsUrlsAreSet() {
        // given
        Map<String, String> applicationProperties = Map.of("dev.clutcher.security.handlers.graphql.urls", "/graphql,/graphiql");

        // when
        SecurityExceptionHandlerProperties.HandlerConfig handler = bind(applicationProperties).getHandlers().get("graphql");

        // then
        Assertions.assertTrue(handler.isEnabled());
        Assertions.assertEquals(List.of("/graphql", "/graphiql"), handler.getUrls());
        Assertions.assertEquals(0, handler.getOrder());
    }

    @Test
    void shouldKeepGraphqlHandlerUrlsWhenOnlyItsEnabledIsSetToFalse() {
        // given
        Map<String, String> applicationProperties = Map.of("dev.clutcher.security.handlers.graphql.enabled", "false");

        // when
        SecurityExceptionHandlerProperties.HandlerConfig handler = bind(applicationProperties).getHandlers().get("graphql");

        // then
        Assertions.assertFalse(handler.isEnabled());
        Assertions.assertEquals(List.of("/graphql"), handler.getUrls());
    }

    private SecurityExceptionHandlerProperties bind(Map<String, String> applicationProperties) {
        Binder binder = new Binder(new MapConfigurationPropertySource(applicationProperties));
        SecurityExceptionHandlerProperties properties = new SecurityExceptionHandlerProperties();
        binder.bind("dev.clutcher.security", Bindable.ofInstance(properties));
        return properties;
    }
}
