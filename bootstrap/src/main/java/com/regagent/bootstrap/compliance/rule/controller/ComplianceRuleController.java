package com.regagent.bootstrap.compliance.rule.controller;

import com.regagent.bootstrap.compliance.rule.api.RuleMatchRequest;
import com.regagent.bootstrap.compliance.rule.api.RuleMatchResponse;
import com.regagent.bootstrap.compliance.rule.matcher.ComplianceRuleMatcher;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rule")
public class ComplianceRuleController {

    private final ComplianceRuleMatcher ruleMatcher;

    public ComplianceRuleController(ComplianceRuleMatcher ruleMatcher) {
        this.ruleMatcher = ruleMatcher;
    }

    @PostMapping("/match")
    public RuleMatchResponse match(@Valid @RequestBody RuleMatchRequest request) {
        return new RuleMatchResponse(ruleMatcher.match(request.getText()));
    }
}
