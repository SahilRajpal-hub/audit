package com.ai.audit.consumer;


import com.ai.audit.dto.UserCreatedEvent;
import com.ai.audit.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class UserCreatedConsumer {

    private final AuditService auditService;

    public UserCreatedConsumer(AuditService auditService) {
        this.auditService = auditService;
    }

    @KafkaListener(
            topics = "user-created",
            groupId = "audit-group"
    )
    public void consume(UserCreatedEvent event) {

        auditService.save(event);

    }
}
