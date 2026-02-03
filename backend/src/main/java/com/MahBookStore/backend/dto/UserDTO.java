package com.MahBookStore.backend.dto;
import lombok.Getter;
import lombok.Setter;
import lombok.Data;

@Data
@Getter @Setter
public class UserDTO {
    private Long id;
    private String email;
    private String fullName;
    private Integer age;
    private String password;
}
