package com.ai.AI_Production_Incident_Analyzer.Controller;




import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.AI_Production_Incident_Analyzer.Service.AIIncidentAnalysisService;

@RestController
@RequestMapping("/api/ai")
public class AIIncidentAnalysisController {

    private final AIIncidentAnalysisService aiIncidentAnalysisService;

    public AIIncidentAnalysisController(
            AIIncidentAnalysisService aiIncidentAnalysisService) {
        this.aiIncidentAnalysisService = aiIncidentAnalysisService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<String> analyzeIncident(
            @RequestBody String incidentDetails) {

        String result =
                aiIncidentAnalysisService.analyzeIncident(incidentDetails);

        return ResponseEntity.ok(result);
    }
}
