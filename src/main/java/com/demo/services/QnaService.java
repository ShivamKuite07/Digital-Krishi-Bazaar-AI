package com.demo.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class QnaService {

    private final GeminiService geminiService;
    private final RestTemplate restTemplate = new RestTemplate();

    public QnaService(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    public String answerQuestion(String question) {

        String products =
            restTemplate.getForObject(
                "http://localhost:8080/api/products",
                String.class
            );

        String prompt = """
            Product data:
            %s

            Question:
            %s

            Answer ONLY in plain text. with little sentences and mentioning types where required.
            NOTE IMPORTANT: Any question that you feel is not related to products should be answered by : Not Relevent. 
            """.formatted(products, question);

        return geminiService.askGemini(prompt);
    }
}
