package dev.clutcher.security.starter;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "dev.clutcher.security")
public class SecurityExceptionHandlerProperties {

    private Map<String, HandlerConfig> handlers = createDefaultHandlers();

    public Map<String, HandlerConfig> getHandlers() {
        return handlers;
    }

    public void setHandlers(Map<String, HandlerConfig> handlers) {
        Map<String, HandlerConfig> mergedHandlers = createDefaultHandlers();
        if (handlers != null) {
            handlers.forEach((handlerName, configuredHandler) -> mergedHandlers.merge(handlerName, configuredHandler, HandlerConfig::mergeOverrides));
        }
        this.handlers = mergedHandlers;
    }

    private Map<String, HandlerConfig> createDefaultHandlers() {
        Map<String, HandlerConfig> defaults = new HashMap<>();
        
        //Default handler
        HandlerConfig defaultHandler = new HandlerConfig();
        defaultHandler.setEnabled(true);
        defaultHandler.setUrls(List.of("/**"));
        defaultHandler.setOrder(100);
        defaults.put("default", defaultHandler);
        
        //GraphQL handler
        HandlerConfig graphqlHandler = new HandlerConfig();
        graphqlHandler.setEnabled(true);
        graphqlHandler.setUrls(List.of("/graphql"));
        graphqlHandler.setOrder(0);
        defaults.put("graphql", graphqlHandler);
        
        return defaults;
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

        private HandlerConfig mergeOverrides(HandlerConfig configuredHandler) {
            HandlerConfig mergedHandler = new HandlerConfig();
            mergedHandler.enabled = configuredHandler.enabled == null ? enabled : configuredHandler.enabled;
            mergedHandler.urls = configuredHandler.urls == null ? urls : configuredHandler.urls;
            mergedHandler.order = configuredHandler.order == null ? order : configuredHandler.order;
            return mergedHandler;
        }
    }
}