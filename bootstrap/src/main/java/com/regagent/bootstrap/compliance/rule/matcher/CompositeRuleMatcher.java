package com.regagent.bootstrap.compliance.rule.matcher;

import com.regagent.bootstrap.compliance.rule.model.RiskHit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Primary
@Component
public class CompositeRuleMatcher implements ComplianceRuleMatcher {

    private final List<ComplianceRuleMatcher> matchers;

    public CompositeRuleMatcher(KeywordRuleMatcher keywordRuleMatcher, RegexRuleMatcher regexRuleMatcher) {
        this.matchers = List.of(keywordRuleMatcher, regexRuleMatcher);
    }

    @Override
    public List<RiskHit> match(String text) {
        if (!StringUtils.hasText(text)) {
            return List.of();
        }

        Map<String, RiskHit> deduplicatedHits = new LinkedHashMap<>();
        for (ComplianceRuleMatcher matcher : matchers) {
            for (RiskHit hit : matcher.match(text)) {
                deduplicatedHits.putIfAbsent(deduplicateKey(hit), hit);
            }
        }

        List<RiskHit> hits = new ArrayList<>(deduplicatedHits.values());
        hits.sort(Comparator
                .comparing(RiskHit::getStartOffset, Comparator.nullsLast(Integer::compareTo))
                .thenComparing(RiskHit::getEndOffset, Comparator.nullsLast(Integer::compareTo))
                .thenComparing(RiskHit::getRuleCode, Comparator.nullsLast(String::compareTo)));
        return hits;
    }

    private String deduplicateKey(RiskHit hit) {
        return hit.getRuleCode() + ":" + hit.getMatchedText() + ":" + hit.getStartOffset() + ":" + hit.getEndOffset();
    }
}
