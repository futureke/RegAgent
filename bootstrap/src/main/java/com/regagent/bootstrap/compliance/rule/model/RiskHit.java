package com.regagent.bootstrap.compliance.rule.model;

public class RiskHit {

    private String ruleCode;
    private String riskType;
    private String severity;
    private String matchedText;
    private Integer startOffset;
    private Integer endOffset;
    private String description;
    private String suggestion;

    public static RiskHit of(ComplianceRule rule, String matchedText, int startOffset, int endOffset) {
        RiskHit hit = new RiskHit();
        hit.setRuleCode(rule.getRuleCode());
        hit.setRiskType(rule.getRiskType());
        hit.setSeverity(rule.getSeverity());
        hit.setMatchedText(matchedText);
        hit.setStartOffset(startOffset);
        hit.setEndOffset(endOffset);
        hit.setDescription(rule.getDescription());
        hit.setSuggestion(rule.getSuggestion());
        return hit;
    }

    public String getRuleCode() {
        return ruleCode;
    }

    public void setRuleCode(String ruleCode) {
        this.ruleCode = ruleCode;
    }

    public String getRiskType() {
        return riskType;
    }

    public void setRiskType(String riskType) {
        this.riskType = riskType;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getMatchedText() {
        return matchedText;
    }

    public void setMatchedText(String matchedText) {
        this.matchedText = matchedText;
    }

    public Integer getStartOffset() {
        return startOffset;
    }

    public void setStartOffset(Integer startOffset) {
        this.startOffset = startOffset;
    }

    public Integer getEndOffset() {
        return endOffset;
    }

    public void setEndOffset(Integer endOffset) {
        this.endOffset = endOffset;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(String suggestion) {
        this.suggestion = suggestion;
    }
}
