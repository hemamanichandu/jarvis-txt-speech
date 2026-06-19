package com.example.controller;

import com.example.service.TextToSpeechService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tts")
public class TTSController
{

    private final TextToSpeechService textToSpeechService;

    public TTSController(TextToSpeechService textToSpeechService) {
        this.textToSpeechService = textToSpeechService;
    }

    @GetMapping("/speak")
    public String speak(@RequestParam String text) {

        textToSpeechService.speak(text);

        return "Speaking: " + text;
    }
}