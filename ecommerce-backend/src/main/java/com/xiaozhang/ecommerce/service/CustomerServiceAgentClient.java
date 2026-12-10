package com.xiaozhang.ecommerce.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.xiaozhang.ecommerce.dto.AgentChatRequest;
import com.xiaozhang.ecommerce.dto.AgentResumeRequest;

public interface CustomerServiceAgentClient {

    JsonNode chat(AgentChatRequest request);

    JsonNode resume(AgentResumeRequest request);
}
