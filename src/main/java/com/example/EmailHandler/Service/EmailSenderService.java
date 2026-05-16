package com.example.EmailHandler.Service;

import com.example.EmailHandler.Dto.EmailRequestDto;
import com.example.EmailHandler.Dto.ResponseWrapperDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailSenderService {

    private final JavaMailSender javaMailSender;

    public ResponseWrapperDto SendMail(EmailRequestDto emailRequestDto){

        SimpleMailMessage message=new SimpleMailMessage();

        message.setFrom(emailRequestDto.getFrom());
        message.setTo(emailRequestDto.getTo());
        message.setSubject("FollowUp to your requestMail");
        message.setText(emailRequestDto.getContent());

        javaMailSender.send(message);

        return ResponseWrapperDto.builder()
                .status(200L)
                .message("Mail sent successfully")
                .build();
    }

}
