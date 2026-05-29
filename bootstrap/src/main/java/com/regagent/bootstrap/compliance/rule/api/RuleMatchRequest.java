package com.regagent.bootstrap.compliance.rule.api;

import jakarta.validation.constraints.NotBlank;

public class RuleMatchRequest {

    @NotBlank
    private String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
