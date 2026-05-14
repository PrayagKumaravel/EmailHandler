package com.example.EmailHandler.Repository;

import com.example.EmailHandler.Entity.EmailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepository extends JpaRepository<EmailEntity,Long> {

}
