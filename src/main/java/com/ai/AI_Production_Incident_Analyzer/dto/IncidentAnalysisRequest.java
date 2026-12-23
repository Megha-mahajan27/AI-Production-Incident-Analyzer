package com.ai.AI_Production_Incident_Analyzer.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class IncidentAnalysisRequest {

    @NotBlank(message = "Service name is required")
    private String serviceName;

    @NotBlank(message = "Error log is required")
    private String errorLog;
}