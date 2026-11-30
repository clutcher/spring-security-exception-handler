package dev.clutcher.security.starter;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "dev.clutcher.security")
public class SecurityExceptionHandlerProperties {

    private static final int DEFAULT_HANDLER_ORDER = 100;
    private static final int GRAPHQL_HANDLER_ORDER = 0;

    private Map<String, HandlerConfig> handlers = createBuiltInHandlersByNameMap();

    public Map<String, HandlerConfig> getHandlers() {
        return handlers;
    }

    public void setHandlers(Map<String, HandlerConfig> handlers) {
        Map<String, HandlerConfig> mergedHandlersByNameMap = createBuiltInHandlersByNameMap();
        if (handlers != null) {
            handlers.forEach((handlerName, configuredHandler) -> mergedHandlersByNameMap.merge(handlerName, configuredHandler, HandlerConfig::mergeOverrides));
        }

        this.handlers = mergedHandlersByNameMap;
    }

    private Map<String, HandlerConfig> createBuiltInHandlersByNameMap() {
        Map<String, HandlerConfig> builtInHandlersByNameMap = new HashMap<>();
        builtInHandlersByNameMap.put("default", HandlerConfig.createEnabled(List.of("/**"), DEFAULT_HANDLER_ORDER));
        builtInHandlersByNameMap.put("graphql", HandlerConfig.createEnabled(List.of("/graphql"), GRAPHQL_HANDLER_ORDER));
        return builtInHandlersByNameMap;
    }

    public static class HandlerConfig {
        private static final int UNSET_ORDER = 100;

        private Boolean enabled;
        private List<String> urls;
        private Integer order;

        public boolean isEnabled() {
            return Boolean.TRUE.equals(enabled);
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public List<String> getUrls() {
            return urls == null ? List.of() : urls;
        }

        public void setUrls(List<String> urls) {
            this.urls = urls;
        }

        public int getOrder() {
            return order == null ? UNSET_ORDER : order;
        }

        public void setOrder(int order) {
            this.order = order;
        }

        private static HandlerConfig createEnabled(List<String> urls, int order) {
            HandlerConfig enabledHandler = new HandlerConfig();
            enabledHandler.enabled = true;
            enabledHandler.urls = urls;
            enabledHandler.order = order;
            return enabledHandler;
        }

        private HandlerConfig mergeOverrides(HandlerConfig configuredHandler) {
            HandlerConfig mergedHandler = new HandlerConfig();
            mergedHandler.enabled = configuredHandler.enabled == null ? enabled : configuredHandler.enabled;
            mergedHandler.urls = configuredHandler.urls == null ? urls : configuredHandler.urls;
            mergedHandler.order = configuredHandler.order == null ? order : configuredHandler.order;
            return mergedHandler;
        }
    }
}