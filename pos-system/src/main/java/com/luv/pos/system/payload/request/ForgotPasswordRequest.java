package com.luv.pos.system.payload.request;

import lombok.Data;

@Data
public class ForgotPasswordRequest {
    private String email;
}