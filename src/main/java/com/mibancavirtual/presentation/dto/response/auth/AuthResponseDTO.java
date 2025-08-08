package com.mibancavirtual.presentation.dto.response.auth;

import lombok.*;

@Getter @Setter @Builder @AllArgsConstructor @NoArgsConstructor
public class AuthResponseDTO {
    private Long id;
    private String username;
    private String email;
    private String fullName;
}
