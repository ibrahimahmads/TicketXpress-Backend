package com.ibrahimahmad.ticketxpress.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Getter
@Setter
public class Events {
    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;
    private String eventName;
    private LocalDateTime eventDate;
    private String location;
    private String bannerUrl;
}
