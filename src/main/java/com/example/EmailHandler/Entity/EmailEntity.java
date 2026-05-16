package com.example.EmailHandler.Entity;

import com.example.EmailHandler.Enum.MoodEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "email-data")
@Builder
public class EmailEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Email
    private String sender;

    @Email
    private String receiver;

    @Column(columnDefinition = "TEXT", length = 5000)
    private String request;

    @Column(columnDefinition = "TEXT", length = 5000)//length=x says that, the value at this field can have maximum length of x
    private String response;

    @Enumerated(EnumType.STRING)
    private MoodEnum mood;
}
