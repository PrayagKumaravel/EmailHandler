package com.example.EmailHandler.Controller;

import com.example.EmailHandler.Dto.EmailRequestDto;
import com.example.EmailHandler.Dto.ResponseWrapperDto;
import com.example.EmailHandler.Service.EmailGenerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/groq")
@RequiredArgsConstructor
public class GroqController {

    private final EmailGenerationService emailGenerationService;

    @GetMapping("/test")
    public ResponseWrapperDto tester(@RequestBody EmailRequestDto emailRequestDto){
        return emailGenerationService.ProcessMail(emailRequestDto);
    }
}
