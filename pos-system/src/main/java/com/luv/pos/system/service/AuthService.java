package com.luv.pos.system.service;

import com.luv.pos.system.exception.UserException;
import com.luv.pos.system.payload.dto.UserDTO;
import com.luv.pos.system.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse login(String username, String password) throws UserException;
    AuthResponse signup(UserDTO req) throws UserException;

    void createPasswordResetToken(String email) throws UserException;
    void resetPassword(String token, String newPassword);
}
