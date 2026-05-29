package com.regagent.bootstrap.compliance.rule.api;

import com.regagent.bootstrap.compliance.rule.model.RiskHit;
import java.util.List;

public class RuleMatchResponse {

    private List<RiskHit> hits;

    public RuleMatchResponse(List<RiskHit> hits) {
        this.hits = hits;
    }

    public List<RiskHit> getHits() {
        return hits;
    }

    public void setHits(List<RiskHit> hits) {
        this.hits = hits;
    }
}
