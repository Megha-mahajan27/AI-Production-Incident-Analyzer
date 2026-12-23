package com.ai.AI_Production_Incident_Analyzer.Service;




import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AIIncidentAnalysisService {

    private final ChatClient chatClient;

    public AIIncidentAnalysisService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String analyzeIncident(String incidentDetails) {

        String prompt = """
                You are an expert Production Incident Analyzer.

                Analyze the following production incident.

                Incident Details:
                %s

                Provide the analysis in the following sections:

                1. Incident Summary
                2. Root Cause Analysis
                3. Severity Level (LOW, MEDIUM, HIGH, CRITICAL)
                4. Technical Explanation
                5. Recommended Solution
                6. Prevention Strategies

                Give practical and technically accurate recommendations.
                """.formatted(incidentDetails);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
