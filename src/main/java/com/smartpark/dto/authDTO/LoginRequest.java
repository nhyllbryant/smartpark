package com.smartpark.dto.authDTO;

import lombok.*;
import javax.validation.constraints.*;

@Getter @Setter
public class LoginRequest {
    @NotBlank private String username;
    @NotBlank private String password;
}

