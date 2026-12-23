package com.ai.AI_Production_Incident_Analyzer.Entity;




import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "incidents")
@Data
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;

    @Column(length = 5000)
    private String errorLog;

    private String category;

    private String severity;

    @Column(length = 2000)
    private String probableCause;

    @Column(length = 2000)
    private String recommendedAction;

    private Integer priority;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }
}