package com.regagent.bootstrap.compliance.rule.matcher;

import com.regagent.bootstrap.compliance.rule.model.RiskHit;
import java.util.List;

public interface ComplianceRuleMatcher {

    List<RiskHit> match(String text);
}
