package com.example.EmailHandler.Dto.GroqDto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class GroqResponseDto {
    private String id;

    private String Object;

    private String created;

    private String model;

    private List<ChoiceDto> choices;

    private UsageDto usage;

    private String usage_breakdown;

    private String system_fingerprint;

    private XGroqDto x_groq;

    private String service_tier;
}
