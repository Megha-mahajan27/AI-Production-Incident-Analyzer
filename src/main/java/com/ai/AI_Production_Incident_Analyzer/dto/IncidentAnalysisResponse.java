package com.ai.AI_Production_Incident_Analyzer.dto;



import lombok.Data;
import java.time.LocalDateTime;

@Data
public class IncidentAnalysisResponse {

    private Long incidentId;

    private String serviceName;

    private String category;

    private String severity;

    private String probableCause;

    private String recommendedAction;

    private Integer priority;

    private LocalDateTime createdAt;
}