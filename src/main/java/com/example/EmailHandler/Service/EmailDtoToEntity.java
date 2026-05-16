package com.example.EmailHandler.Service;

import com.example.EmailHandler.Dto.EmailRequestDto;
import com.example.EmailHandler.Entity.EmailEntity;
import org.springframework.stereotype.Service;

@Service
public class EmailDtoToEntity {

    public EmailEntity emailDtoToEntity(EmailRequestDto emailRequestDto,String requestContent){
        return EmailEntity.builder()
                .sender(emailRequestDto.getTo())
                .receiver(emailRequestDto.getTo())
                .request(requestContent)
                .response(emailRequestDto.getContent())
                .mood(emailRequestDto.getMood())
                .build();
    }
}
