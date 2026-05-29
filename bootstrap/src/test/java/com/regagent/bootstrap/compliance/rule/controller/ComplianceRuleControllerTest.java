package com.regagent.bootstrap.compliance.rule.controller;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.regagent.bootstrap.RegAgentApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = RegAgentApplication.class)
@AutoConfigureMockMvc
class ComplianceRuleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnStructuredRiskHits() throws Exception {
        mockMvc.perform(post("/api/rule/match")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"本产品稳赚不赔，适合所有投资者。\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.hits[*].riskType", hasItem("GUARANTEED_RETURN")))
                .andExpect(jsonPath("$.hits[*].riskType", hasItem("SUITABILITY_GENERALIZATION")))
                .andExpect(jsonPath("$.hits[*].matchedText", hasItem("稳赚不赔")));
    }
}
