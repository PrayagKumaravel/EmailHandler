package com.example.EmailHandler.Service;

import com.example.EmailHandler.Dto.EmailRequestDto;
import com.example.EmailHandler.Dto.GroqDto.GroqRequestDto;
import com.example.EmailHandler.Dto.GroqDto.GroqResponseDto;
import com.example.EmailHandler.Dto.GroqDto.MessageDto;
import com.example.EmailHandler.Dto.ResponseWrapperDto;
import com.example.EmailHandler.Enum.MoodEnum;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmailGenerationService {

    private final WebClient webClient;

    @Value("${groq.api.url}")
    private String url;

    @Value("${groq.api.key}")
    private String key;

    public ResponseWrapperDto ProcessMail(EmailRequestDto emailRequestDto){

        String content=GenerateContent(emailRequestDto.getContent(),emailRequestDto.getMood());
        String responseContent=ParseTheResponse(HitTheApi(GenerateGroqRequest(content,emailRequestDto.getModel())));
        return ResponseWrapperDto.builder()
                .status(200L)
                .message("Content generation was successfully")
                .email(EmailRequestDto.builder()
                        .content(responseContent)
                        .build())
                .build();
    }

    public String GenerateContent(String requestMail, MoodEnum Mood){
        StringBuilder request=new StringBuilder();
        request.append("""
You are writing an email reply on behalf of the user.
Pretend the email is being written by a real software engineer.

Rules:
- Never mention being an AI, assistant, or language model.
- Reply naturally like a real human.
- Keep the tone realistic and conversational.
- Do not add disclaimers or explanations.
- Only generate the email reply body.
- Do not include subject lines unless asked.
- Write confidently and professionally.

Mood:
""");
        switch(Mood){
            case Friendly -> {
                request.append("Friendly\n");
            }
            case Professional -> {
                request.append("Professional\n");
            }
            case Angry -> {
                request.append("Angry\n");
            }
            default -> {
                request.append("normal\n");
            }
        }
        request.append(requestMail);
        return request.toString();
    }

    public GroqRequestDto GenerateGroqRequest(String content,String model){
        return GroqRequestDto.builder()
                .model(model)
                .messages(
                        List.of(MessageDto.builder()
                                .role("user")
                                .content(content)
                                .build()
                        )
                )
                .build();
    }

    public GroqResponseDto HitTheApi(GroqRequestDto groqRequestDto){
        return webClient.post()
                .uri(url)
                .header("Authorization","Bearer "+key)
                .bodyValue(groqRequestDto)
                .retrieve()
                .bodyToMono(GroqResponseDto.class)
                .block();
    }

    public String ParseTheResponse(GroqResponseDto groqResponseDto){

        return groqResponseDto.getChoices()!=null?
                groqResponseDto.getChoices().get(0).getMessage().getContent()
                :"";
    }
}



