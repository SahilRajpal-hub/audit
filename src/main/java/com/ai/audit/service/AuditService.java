package com.ai.audit.service;

import com.ai.audit.dto.UserCreatedEvent;
import com.ai.audit.entity.AuditEvent;
import com.ai.audit.repository.AuditRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    private final AuditRepository repository;
    private final ObjectMapper objectMapper;

    public AuditService(AuditRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    public void save(UserCreatedEvent event) {

        try {

            AuditEvent audit = AuditEvent.builder()
                    .eventType("USER_CREATED")
                    .payload(objectMapper.writeValueAsString(event))
                    .createdAt(LocalDateTime.now())
                    .build();

            repository.save(audit);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
