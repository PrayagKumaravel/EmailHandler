package com.example.EmailHandler.Dto.GroqDto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class UsageDto {

    private Double queue_time;

    private Double prompt_tokens;

    private Double prompt_time;

    private Double completion_token;

    private Double completion_time;

    private Double total_tokens;

     private Double total_time;
}
