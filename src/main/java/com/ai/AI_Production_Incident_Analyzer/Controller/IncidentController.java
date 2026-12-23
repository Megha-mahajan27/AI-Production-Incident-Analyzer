package com.ai.AI_Production_Incident_Analyzer.Controller;




import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ai.AI_Production_Incident_Analyzer.Entity.Incident;
import com.ai.AI_Production_Incident_Analyzer.Repository.IncidentRepository;
import com.ai.AI_Production_Incident_Analyzer.Service.IncidentAnalysisService;
import com.ai.AI_Production_Incident_Analyzer.dto.IncidentAnalysisRequest;
import com.ai.AI_Production_Incident_Analyzer.dto.IncidentAnalysisResponse;
import com.ai.AI_Production_Incident_Analyzer.dto.IncidentStatisticsResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentAnalysisService incidentAnalysisService;
    private final IncidentRepository incidentRepository;

    public IncidentController(
            IncidentAnalysisService incidentAnalysisService,
            IncidentRepository incidentRepository) {
        this.incidentAnalysisService = incidentAnalysisService;
        this.incidentRepository = incidentRepository;
    }

    @PostMapping("/analyze")
    public ResponseEntity<IncidentAnalysisResponse> analyzeIncident(
            @Valid @RequestBody IncidentAnalysisRequest request) {
        return ResponseEntity.ok(
                incidentAnalysisService.analyzeIncident(request));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Incident>> getIncidentsByCategory(
            @PathVariable String category) {
        return ResponseEntity.ok(
                incidentRepository.findByCategory(category.toUpperCase()));
    }

    @GetMapping("/severity/{severity}")
    public ResponseEntity<List<Incident>> getIncidentsBySeverity(
            @PathVariable String severity) {
        return ResponseEntity.ok(
                incidentRepository.findBySeverity(severity.toUpperCase()));
    }

    @GetMapping("/priority")
    public ResponseEntity<List<Incident>> getIncidentsByPriority() {
        return ResponseEntity.ok(
                incidentRepository.findAllByOrderByPriorityAsc());
    }

    @GetMapping("/statistics")
    public ResponseEntity<IncidentStatisticsResponse> getStatistics() {
        return ResponseEntity.ok(incidentAnalysisService.getStatistics());
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Incident>> getIncidentsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(incidentRepository.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incident> getIncidentById(@PathVariable Long id) {
        return incidentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Incident>> getAllIncidents() {
        return ResponseEntity.ok(incidentRepository.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIncident(@PathVariable Long id) {
        if (!incidentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        incidentRepository.deleteById(id);
        return ResponseEntity.ok("Incident deleted successfully");
    }
}
