package com.example.EmailHandler.Dto;

import com.example.EmailHandler.Enum.MoodEnum;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class EmailRequestDto {
    @Email(message = "MailId is required")
    private String from;

    @Email(message = "MailId is required")
    private String to;

    @NotBlank(message = "Content is required")
    private String content;

    private MoodEnum mood;

    private String autosend;

    private String model;
}
