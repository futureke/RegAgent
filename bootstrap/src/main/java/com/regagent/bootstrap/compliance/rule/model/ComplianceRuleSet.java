package com.regagent.bootstrap.compliance.rule.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ComplianceRuleSet {

    private String version;
    private String scope;
    private List<ComplianceRule> rules = new ArrayList<>();

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public List<ComplianceRule> getRules() {
        return rules;
    }

    public void setRules(List<ComplianceRule> rules) {
        this.rules = rules == null ? new ArrayList<>() : rules;
    }
}
