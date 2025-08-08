package com.mibancavirtual.service.interfaces;


import com.mibancavirtual.presentation.dto.request.auth.LoginRequestDTO;
import com.mibancavirtual.presentation.dto.request.auth.RegisterRequestDTO;
import com.mibancavirtual.presentation.dto.response.auth.AuthResponseDTO;

public interface IAuthService {

    public AuthResponseDTO register(RegisterRequestDTO request);
    public AuthResponseDTO authentication(LoginRequestDTO request);
}
