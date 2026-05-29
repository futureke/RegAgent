package com.regagent.bootstrap.compliance.rule.matcher;

import com.regagent.bootstrap.compliance.rule.model.ComplianceRule;
import com.regagent.bootstrap.compliance.rule.model.RiskHit;
import com.regagent.bootstrap.compliance.rule.repository.ComplianceRuleRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class KeywordRuleMatcher implements ComplianceRuleMatcher {

    private static final String KEYWORD = "KEYWORD";
    private static final String COMPOSITE_HINT = "COMPOSITE_HINT";

    private final ComplianceRuleRepository ruleRepository;

    public KeywordRuleMatcher(ComplianceRuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
    }

    @Override
    public List<RiskHit> match(String text) {
        if (!StringUtils.hasText(text)) {
            return List.of();
        }

        List<RiskHit> hits = new ArrayList<>();
        for (ComplianceRule rule : ruleRepository.findEnabledRules()) {
            if (!supports(rule)) {
                continue;
            }
            for (String pattern : rule.getPatterns()) {
                collectMatches(text, rule, pattern, hits);
            }
        }
        return hits;
    }

    private boolean supports(ComplianceRule rule) {
        String patternType = rule.getPatternType();
        return KEYWORD.equalsIgnoreCase(patternType) || COMPOSITE_HINT.equalsIgnoreCase(patternType);
    }

    private void collectMatches(String text, ComplianceRule rule, String pattern, List<RiskHit> hits) {
        if (!StringUtils.hasText(pattern)) {
            return;
        }

        int fromIndex = 0;
        while (fromIndex < text.length()) {
            int startOffset = text.indexOf(pattern, fromIndex);
            if (startOffset < 0) {
                if (containsAsciiLetter(pattern)) {
                    startOffset = text.toLowerCase(Locale.ROOT).indexOf(pattern.toLowerCase(Locale.ROOT), fromIndex);
                }
                if (startOffset < 0) {
                    return;
                }
            }
            int endOffset = startOffset + pattern.length();
            hits.add(RiskHit.of(rule, text.substring(startOffset, endOffset), startOffset, endOffset));
            fromIndex = Math.max(endOffset, startOffset + 1);
        }
    }

    private boolean containsAsciiLetter(String pattern) {
        for (int i = 0; i < pattern.length(); i++) {
            char current = pattern.charAt(i);
            if ((current >= 'a' && current <= 'z') || (current >= 'A' && current <= 'Z')) {
                return true;
            }
        }
        return false;
    }
}
