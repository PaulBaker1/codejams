package com.example.moonhaiku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.moonhaiku.model.Haiku;
import com.example.moonhaiku.service.HaikuService;
import com.example.moonhaiku.service.HaikuLlmService;

@Controller
public class HomeController {
    private final HaikuService haikuService;
    private final HaikuLlmService haikuLlmService;


    public HomeController(HaikuService haikuService, HaikuLlmService haikuLlmService) {
        this.haikuService = haikuService;
        this.haikuLlmService = haikuLlmService;
    }


    @GetMapping("/") 
    public String home(Model model) {
        Haiku h = haikuService.getRandom();
        model.addAttribute("title", "Moon Haiku");
        model.addAttribute("line1", h.getLine1());
        model.addAttribute("line2", h.getLine2());
        model.addAttribute("line3", h.getLine3());
        return "index";
    }

    @PostMapping("/random")
    public String random() {
        return "redirect:/";
    }

    @GetMapping("/random")
    public String randomGet() {
        return "redirect:/";
    }

        // Add this GET redirect (optional but handy)
    @GetMapping("/ai-haiku")
    public String aiHaikuGet() { return "redirect:/"; }

        // Add a quick log inside your existing POST handler
    @PostMapping("/ai-haiku")
    public String aiHaiku(Model model) {
        System.out.println("POST /ai-haiku received");
        Haiku h = null; boolean ai = false;
        try { h = haikuLlmService.generate(); ai = (h != null); } catch (Exception ignored) {}
        if (!ai) { h = haikuService.getRandom(); model.addAttribute("note","AI unavailable — showing a random haiku."); }
            model.addAttribute("ai", ai);
            model.addAttribute("title", "Moon Haiku");
            model.addAttribute("line1", h.getLine1());
            model.addAttribute("line2", h.getLine2());
            model.addAttribute("line3", h.getLine3());
        return "index";
        }

        // Add a simple GET to check LLM reachability in browser
    @GetMapping("/health/ai")
    public String healthAi(Model model) {
        boolean ok = false;
        try { ok = (haikuLlmService.generate() != null); } catch (Exception ignored) {}
        model.addAttribute("title","Moon Haiku");
        model.addAttribute("line1", ok ? "AI reachable." : "AI unreachable.");
        model.addAttribute("line2","Use the buttons below to test again.");
        model.addAttribute("line3","(See server logs for details.)");
        model.addAttribute("note", ok ? "AI generated — tinyllama" : "AI unavailable — using fallback.");
        model.addAttribute("ai", ok);
        return "index";
        }
}
