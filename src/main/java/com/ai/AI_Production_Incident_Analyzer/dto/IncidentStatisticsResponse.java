package com.ai.AI_Production_Incident_Analyzer.dto;


public class IncidentStatisticsResponse {

    private long totalIncidents;
    private long criticalIncidents;
    private long highIncidents;
    private long mediumIncidents;

    public IncidentStatisticsResponse(
            long totalIncidents,
            long criticalIncidents,
            long highIncidents,
            long mediumIncidents) {

        this.totalIncidents = totalIncidents;
        this.criticalIncidents = criticalIncidents;
        this.highIncidents = highIncidents;
        this.mediumIncidents = mediumIncidents;
    }

    public long getTotalIncidents() {
        return totalIncidents;
    }

    public long getCriticalIncidents() {
        return criticalIncidents;
    }

    public long getHighIncidents() {
        return highIncidents;
    }

    public long getMediumIncidents() {
        return mediumIncidents;
    }
}