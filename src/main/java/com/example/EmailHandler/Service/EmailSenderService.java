package com.example.EmailHandler.Service;

import com.example.EmailHandler.Dto.EmailRequestDto;
import com.example.EmailHandler.Dto.ResponseWrapperDto;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailSenderService {

    public ResponseWrapperDto SendMail(EmailRequestDto emailRequestDto){


        return ResponseWrapperDto.builder()
                .status(200L)
                .message("Mail sent successfully")
                .build();
    }

}
