package com.regagent.bootstrap.compliance.rule.matcher;

import com.regagent.bootstrap.compliance.rule.model.ComplianceRule;
import com.regagent.bootstrap.compliance.rule.model.RiskHit;
import com.regagent.bootstrap.compliance.rule.repository.ComplianceRuleRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class RegexRuleMatcher implements ComplianceRuleMatcher {

    private static final String REGEX = "REGEX";

    private final ComplianceRuleRepository ruleRepository;

    public RegexRuleMatcher(ComplianceRuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    @Override
    public List<RiskHit> match(String text) {
        if (!StringUtils.hasText(text)) {
            return List.of();
        }

        List<RiskHit> hits = new ArrayList<>();
        for (ComplianceRule rule : ruleRepository.findEnabledRules()) {
            if (!REGEX.equalsIgnoreCase(rule.getPatternType())) {
                continue;
            }
            for (String patternText : rule.getPatterns()) {
                collectMatches(text, rule, patternText, hits);
            }
        }
        return hits;
    }

    private void collectMatches(String text, ComplianceRule rule, String patternText, List<RiskHit> hits) {
        if (!StringUtils.hasText(patternText)) {
            return;
        }

        Pattern pattern = compilePattern(rule, patternText);
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            hits.add(RiskHit.of(rule, matcher.group(), matcher.start(), matcher.end()));
        }
    }

    private Pattern compilePattern(ComplianceRule rule, String patternText) {
        try {
            return Pattern.compile(patternText);
        } catch (PatternSyntaxException ex) {
            throw new IllegalArgumentException("Invalid regex pattern in rule " + rule.getRuleCode() + ": " + patternText, ex);
        }
    }
}
