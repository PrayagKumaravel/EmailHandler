package com.example.EmailHandler.Service;

import com.example.EmailHandler.Dto.EmailRequestDto;
import com.example.EmailHandler.Dto.ResponseWrapperDto;
import com.example.EmailHandler.Repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReplyMailService {

    private final EmailRepository emailRepository;
    private final EmailSenderService emailSenderService;
    private final EmailGenerationService emailGenerationService;
    private final EmailDtoToEntity emailDtoToEntity;

    public ResponseWrapperDto ReplyMail(EmailRequestDto emailRequestDto){
        String requestContent=emailRequestDto.getContent();
        emailRequestDto.setContent(emailGenerationService.ProcessMail(emailRequestDto).getEmail().getContent());
        emailRepository.save(emailDtoToEntity.emailDtoToEntity(emailRequestDto,requestContent));
        if(emailRequestDto.getAutosend().equals("YES")){
            return emailSenderService.SendMail(emailRequestDto);
        }
        return ResponseWrapperDto.builder()
                .status(200L)
                .message("Mail Generated Sucessfully")
                .email(emailRequestDto)
                .build();
    }

}
