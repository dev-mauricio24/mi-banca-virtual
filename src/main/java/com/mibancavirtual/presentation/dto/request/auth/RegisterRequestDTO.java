package com.mibancavirtual.presentation.dto.request.auth;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String documentType;
    private String document;
    private String phone;
    private String address;
    private String password;
}
