package com.ai.mcp_client;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Component;

@Component
public class ToolInspector {

    private final ToolCallbackProvider toolCallbackProvider;
    private static final Logger log = LoggerFactory.getLogger(ToolInspector.class);

    public ToolInspector(ToolCallbackProvider toolCallbackProvider) {
        this.toolCallbackProvider = toolCallbackProvider;
    }

    @PostConstruct
    public void logAvailableTools() {
        log.info("Tools available");
        for (ToolCallback tool : toolCallbackProvider.getToolCallbacks()) {
            log.info("{} : {}", tool.getToolDefinition().name(), tool.getToolDefinition().description());
        }
    }
}
