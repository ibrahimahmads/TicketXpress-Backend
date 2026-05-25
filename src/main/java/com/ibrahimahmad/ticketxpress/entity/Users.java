package com.ibrahimahmad.ticketxpress.entity;

import com.ibrahimahmad.ticketxpress.utils.enums.Genders;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Getter
@Setter
public class Users {
    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;
    @Column(unique = true)
    private String username;
    private String fullname;
    private String email;
    private String password;
    private Integer age;
    @Enumerated(EnumType.STRING)
    private Genders gender;
}
