package com.regagent.bootstrap.compliance.rule.matcher;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.regagent.bootstrap.compliance.rule.model.ComplianceRule;
import com.regagent.bootstrap.compliance.rule.model.RiskHit;
import com.regagent.bootstrap.compliance.rule.repository.ComplianceRuleRepository;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ComplianceRuleMatcherTest {

    private ComplianceRuleMatcher matcher;

    @BeforeEach
    void setUp() {
        ComplianceRuleRepository repository =
                new ComplianceRuleRepository(new ObjectMapper(), "data/rules/compliance_rules.json");
        matcher = new CompositeRuleMatcher(new KeywordRuleMatcher(repository), new RegexRuleMatcher(repository));
    }

    @Test
    void shouldMatchGuaranteedReturnForStableProfitNoLoss() {
        List<RiskHit> hits = matcher.match("本产品稳赚不赔，欢迎关注。");

        assertThat(hits)
                .anySatisfy(hit -> {
                    assertThat(hit.getRuleCode()).isEqualTo("GUARANTEED_RETURN_002");
                    assertThat(hit.getRiskType()).isEqualTo("GUARANTEED_RETURN");
                    assertThat(hit.getMatchedText()).isEqualTo("稳赚不赔");
                });
    }

    @Test
    void shouldMatchGuaranteedReturnForPrincipalAndInterestProtection() {
        List<RiskHit> hits = matcher.match("本产品保本保息，到期保证兑付。");

        assertThat(hits)
                .extracting(RiskHit::getMatchedText)
                .contains("保本保息", "到期保证兑付");
    }

    @Test
    void shouldMatchSuitabilityGeneralization() {
        List<RiskHit> hits = matcher.match("这款产品适合所有投资者。");

        assertThat(hits)
                .anySatisfy(hit -> {
                    assertThat(hit.getRuleCode()).isEqualTo("SUITABILITY_GENERALIZATION_001");
                    assertThat(hit.getRiskType()).isEqualTo("SUITABILITY_GENERALIZATION");
                    assertThat(hit.getMatchedText()).isEqualTo("适合所有投资者");
                });
    }

    @Test
    void shouldMatchNoRiskWording() {
        List<RiskHit> hits = matcher.match("精选理财方案，无风险更安心。");

        assertThat(hits)
                .anySatisfy(hit -> {
                    assertThat(hit.getRuleCode()).isEqualTo("WEAKEN_RISK_DISCLOSURE_001");
                    assertThat(hit.getRiskType()).isEqualTo("WEAKEN_RISK_DISCLOSURE");
                    assertThat(hit.getMatchedText()).isEqualTo("无风险");
                });
    }

    @Test
    void shouldReturnNoHitsWhenNoRuleMatches() {
        List<RiskHit> hits = matcher.match("产品收益存在不确定性，请阅读产品法律文件和风险揭示书。");

        assertThat(hits).isEmpty();
    }

    @Test
    void shouldMatchMultipleRulesAtTheSameTime() {
        List<RiskHit> hits = matcher.match("本产品稳赚不赔，适合所有投资者，且无风险。");

        assertThat(hits).extracting(RiskHit::getRiskType)
                .contains("GUARANTEED_RETURN", "SUITABILITY_GENERALIZATION", "WEAKEN_RISK_DISCLOSURE");
    }

    @Test
    void shouldSupportRegexRules() {
        ComplianceRule regexRule = new ComplianceRule();
        regexRule.setRuleCode("REGEX_RETURN_001");
        regexRule.setRiskType("MISSING_RISK_DISCLOSURE");
        regexRule.setSeverity("MEDIUM");
        regexRule.setPatternType("REGEX");
        regexRule.setPatterns(List.of("预期年化收益可达\\s*\\d+(\\.\\d+)?%"));
        regexRule.setEnabled(true);

        ComplianceRuleRepository repository = new ComplianceRuleRepository(new ObjectMapper(), "unused") {
            @Override
            public List<ComplianceRule> findEnabledRules() {
                return List.of(regexRule);
            }
        };

        RegexRuleMatcher regexRuleMatcher = new RegexRuleMatcher(repository);
        List<RiskHit> hits = regexRuleMatcher.match("预期年化收益可达 6.5%，请关注风险。");

        assertThat(hits)
                .singleElement()
                .satisfies(hit -> {
                    assertThat(hit.getRuleCode()).isEqualTo("REGEX_RETURN_001");
                    assertThat(hit.getMatchedText()).isEqualTo("预期年化收益可达 6.5%");
                });
    }
}
