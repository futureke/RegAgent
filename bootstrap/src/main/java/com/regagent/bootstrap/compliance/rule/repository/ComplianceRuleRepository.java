package com.regagent.bootstrap.compliance.rule.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.regagent.bootstrap.compliance.rule.model.ComplianceRule;
import com.regagent.bootstrap.compliance.rule.model.ComplianceRuleSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ComplianceRuleRepository {

    private final ObjectMapper objectMapper;
    private final String ruleFile;

    private volatile List<ComplianceRule> cachedRules;

    public ComplianceRuleRepository(
            ObjectMapper objectMapper,
            @Value("${regagent.compliance.rule-file:data/rules/compliance_rules.json}") String ruleFile) {
        this.objectMapper = objectMapper;
        this.ruleFile = ruleFile;
    }

    public List<ComplianceRule> findEnabledRules() {
        return findAll().stream()
                .filter(ComplianceRule::isEnabled)
                .toList();
    }

    public List<ComplianceRule> findAll() {
        List<ComplianceRule> rules = cachedRules;
        if (rules == null) {
            synchronized (this) {
                rules = cachedRules;
                if (rules == null) {
                    rules = loadRules();
                    cachedRules = rules;
                }
            }
        }
        return rules;
    }

    private List<ComplianceRule> loadRules() {
        try (InputStream inputStream = openRuleFile()) {
            ComplianceRuleSet ruleSet = objectMapper.readValue(inputStream, ComplianceRuleSet.class);
            return List.copyOf(ruleSet.getRules());
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to load compliance rules from " + ruleFile, ex);
        }
    }

    private InputStream openRuleFile() throws IOException {
        for (Path candidate : List.of(Path.of(ruleFile), Path.of("..").resolve(ruleFile))) {
            if (Files.isRegularFile(candidate)) {
                return Files.newInputStream(candidate);
            }
        }

        InputStream classpathStream = getClass().getClassLoader().getResourceAsStream(ruleFile);
        if (classpathStream != null) {
            return classpathStream;
        }

        throw new IOException("Rule file not found: " + ruleFile);
    }
}
