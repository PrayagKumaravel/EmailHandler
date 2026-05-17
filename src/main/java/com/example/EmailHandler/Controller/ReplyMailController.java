package com.example.EmailHandler.Controller;

import com.example.EmailHandler.Dto.EmailRequestDto;
import com.example.EmailHandler.Dto.ResponseWrapperDto;
import com.example.EmailHandler.Service.ReplyMailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
@CrossOrigin(value = "*")
public class ReplyMailController {

    private final ReplyMailService replyMailService;

    @PostMapping("/reply")   // ← change this
    public ResponseWrapperDto ReplyMail(@RequestBody EmailRequestDto emailRequestDto) {
        return replyMailService.ReplyMail(emailRequestDto);
    }
}
