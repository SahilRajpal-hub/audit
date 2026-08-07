package com.ai.audit.dto;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCreatedEvent {

    private Long userId;

    private String firstName;

    private String lastName;

    private String email;

}