package com.ai.AI_Production_Incident_Analyzer.Service;


import org.springframework.stereotype.Service;

import com.ai.AI_Production_Incident_Analyzer.Entity.Incident;
import com.ai.AI_Production_Incident_Analyzer.Repository.IncidentRepository;
import com.ai.AI_Production_Incident_Analyzer.dto.IncidentAnalysisRequest;
import com.ai.AI_Production_Incident_Analyzer.dto.IncidentAnalysisResponse;
import com.ai.AI_Production_Incident_Analyzer.dto.IncidentStatisticsResponse;

import java.util.List;

@Service
public class IncidentAnalysisService {

    private final IncidentRepository incidentRepository;

    public IncidentAnalysisService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public IncidentAnalysisResponse analyzeIncident(IncidentAnalysisRequest request) {

        String errorLog = request.getErrorLog().toLowerCase();

        String category;
        String severity;
        String probableCause;
        String recommendedAction;
        Integer priority;

        if (errorLog.contains("database") || errorLog.contains("connection pool")) {
            category = "DATABASE_FAILURE";
            severity = "HIGH";
            probableCause = "Database connectivity or connection pool issue";
            recommendedAction = "Check database availability and connection pool configuration";
            priority = 1;

        } else if (errorLog.contains("timeout")) {
            category = "SERVICE_TIMEOUT";
            severity = "HIGH";
            probableCause = "Service is taking too long to respond";
            recommendedAction = "Check service latency and dependent services";
            priority = 1;

        } else if (errorLog.contains("outofmemory") || errorLog.contains("memory")) {
            category = "MEMORY_FAILURE";
            severity = "CRITICAL";
            probableCause = "Application memory exhaustion";
            recommendedAction = "Inspect memory usage and heap configuration";
            priority = 1;

        } else if (errorLog.contains("unauthorized") || errorLog.contains("forbidden")) {
            category = "AUTHENTICATION_FAILURE";
            severity = "MEDIUM";
            probableCause = "Authentication or authorization failure";
            recommendedAction = "Verify credentials, tokens and access permissions";
            priority = 2;

        } else {
            category = "UNKNOWN_FAILURE";
            severity = "MEDIUM";
            probableCause = "Root cause could not be determined from known patterns";
            recommendedAction = "Inspect application logs and service dependencies";
            priority = 3;
        }

        Incident incident = new Incident();

        incident.setServiceName(request.getServiceName());
        incident.setErrorLog(request.getErrorLog());
        incident.setCategory(category);
        incident.setSeverity(severity);
        incident.setProbableCause(probableCause);
        incident.setRecommendedAction(recommendedAction);
        incident.setPriority(priority);

        Incident savedIncident = incidentRepository.save(incident);

        IncidentAnalysisResponse response = new IncidentAnalysisResponse();

        response.setIncidentId(savedIncident.getId());
        response.setServiceName(savedIncident.getServiceName());
        response.setCategory(savedIncident.getCategory());
        response.setSeverity(savedIncident.getSeverity());
        response.setProbableCause(savedIncident.getProbableCause());
        response.setRecommendedAction(savedIncident.getRecommendedAction());
        response.setPriority(savedIncident.getPriority());
        response.setCreatedAt(savedIncident.getCreatedAt());

        return response;
    }

    public IncidentStatisticsResponse getStatistics() {

        List<Incident> incidents = incidentRepository.findAll();

        long total = incidents.size();

        long critical = incidents.stream()
                .filter(i -> "CRITICAL".equals(i.getSeverity()))
                .count();

        long high = incidents.stream()
                .filter(i -> "HIGH".equals(i.getSeverity()))
                .count();

        long medium = incidents.stream()
                .filter(i -> "MEDIUM".equals(i.getSeverity()))
                .count();

        return new IncidentStatisticsResponse(
                total, critical, high, medium);
    }
}
