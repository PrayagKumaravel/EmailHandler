package com.example.EmailHandler.Entity;

import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass // to say this is a super class and not entity...
// the features of this class will be inherited by ots child class...
//that's why I used MappedSuperClass
public class BaseEntity {
    @CreationTimestamp
    private final LocalDateTime createdAt=LocalDateTime.now();

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
