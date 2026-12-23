package com.ai.AI_Production_Incident_Analyzer.Repository;





import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ai.AI_Production_Incident_Analyzer.Entity.Incident;



public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findBySeverity(String severity);

    List<Incident> findByCategory(String category);

    List<Incident> findAllByOrderByPriorityAsc();

}
