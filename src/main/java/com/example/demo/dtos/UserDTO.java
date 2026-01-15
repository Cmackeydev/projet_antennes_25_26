package com.example.demo.dtos;

import com.example.demo.entities.Message;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserDTO {
    private Long id;
    private String username;
    private String firstName;
    private Date dob;
    List<Message> messageList;
}
/***
 * {
 *     "username":"test",
 *     "firstName":"testFirstname",
 *     "dob":
 * }
 */