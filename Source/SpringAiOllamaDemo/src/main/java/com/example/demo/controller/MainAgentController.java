package com.example.demo.controller;

import com.example.demo.service.CoderAgentService;
import com.example.demo.service.TesterAgentService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/agent")
public class MainAgentController {

    private final CoderAgentService coderAgent;
    private final TesterAgentService testerAgent;

    public MainAgentController(CoderAgentService coderAgent, TesterAgentService testerAgent) {
        this.coderAgent = coderAgent;
        this.testerAgent = testerAgent;
    }

    @PostMapping("/generate")
    public Map<String, String> generateAndTest(@RequestBody String requirement) {
        // 1. Coder Agent generates code
        String generatedCode = coderAgent.generateCode(requirement);

        // 2. Tester Agent verifies code
        String verificationResult = testerAgent.verifyCode(generatedCode);

        // 3. Orchestrator aggregates results
        Map<String, String> result = new HashMap<>();
        result.put("requirement", requirement);
        result.put("generatedCode", generatedCode);
        result.put("verificationReport", verificationResult);

        return result;
    }
}
