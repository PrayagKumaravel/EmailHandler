package com.example.EmailHandler.Controller;

import com.example.EmailHandler.Dto.EmailRequestDto;
import com.example.EmailHandler.Dto.ResponseWrapperDto;
import com.example.EmailHandler.Service.ReplyMailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class ReplyMailController {

    private final ReplyMailService replyMailService;

    @GetMapping("/reply")
    public ResponseWrapperDto ReplyMail(@RequestBody EmailRequestDto emailRequestDto){
        return replyMailService.ReplyMail(emailRequestDto);
    }
}
