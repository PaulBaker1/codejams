package com.example.moonhaiku.service;

import com.example.moonhaiku.model.Haiku;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HaikuLlmService {
  private final boolean enabled;
  private final String baseUrl, model;
  private final RestTemplate http = new RestTemplate();
  private final ObjectMapper om = new ObjectMapper();

  public HaikuLlmService(
      @Value("${llm.enabled:true}") boolean enabled,
      @Value("${llm.baseUrl:http://localhost:11434}") String baseUrl,
      @Value("${llm.model:tinyllama:latest}") String model) {
    this.enabled = enabled; this.baseUrl = baseUrl; this.model = model;
  }

    // Replace the RestTemplate field + generate() with logging + timeouts (<= 40 lines)

    public Haiku generate() {
    if (!enabled) return null;
    try {
        String prompt =
            "Write EXACTLY 3 lines of a moon haiku.\n" +
            "No title, no quotes, no numbering, no extra text.\n" +
            "Output must be ONLY three lines.";
        // Build JSON safely (escapes newlines/quotes)
        java.util.Map<String,Object> payload = new java.util.HashMap<>();
        payload.put("model", model);
        payload.put("prompt", prompt);
        payload.put("stream", false);

        String json = om.writeValueAsString(payload);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        System.out.println("[LLM] POST " + baseUrl + "/api/generate");
        ResponseEntity<String> resp = http.postForEntity(
            baseUrl + "/api/generate", new HttpEntity<>(json, headers), String.class);
        System.out.println("[LLM] status=" + resp.getStatusCodeValue());
        System.out.println("[LLM] body=" + (resp.getBody()!=null ? resp.getBody() : "<null>"));

        String text = sanitize(parseText(resp.getBody()));
        String[] L = text.split("\\r?\\n");
        return new Haiku(
            L.length>0?L[0]:"Silver crescent hangs,",
            L.length>1?L[1]:"Over quiet purple skies,",
            L.length>2?L[2]:"Owls whisper softly."
        );
    } catch (Exception e) {
        System.out.println("[LLM][ERROR] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        return null;
        }
    }



  private String parseText(String body) {
    try { JsonNode n = om.readTree(body); return n.path("response").asText(""); }
    catch (Exception e) { return ""; }
  }

  private String sanitize(String raw) {
    if (raw == null) raw = "";
    String[] lines = raw.replace("\r","").split("\n");
    java.util.List<String> out = new java.util.ArrayList<>();
    for (String s : lines) {
      s = s.replaceAll("^\\s*[-*•\\d.>\\)]+\\s*", "").trim();
      if (!s.isEmpty()) out.add(s);
      if (out.size()==3) break;
    }
    while (out.size()<3) out.add("…");
    return String.join("\n", out.subList(0,3));
  }
}
