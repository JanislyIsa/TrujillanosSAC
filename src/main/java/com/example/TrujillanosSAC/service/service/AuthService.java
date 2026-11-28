package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.LoginRequestDTO;
import com.example.TrujillanosSAC.dto.LoginResponseDTO;

public interface AuthService {
    /** Lanza AuthenticationException si el usuario o la contraseña no son válidos. */
    LoginResponseDTO login(LoginRequestDTO request);
}
