package com.post_hub.iam_service.model.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserRequest implements Serializable {

    @NotBlank(message = "Username cannot be empty")
    private String username;
//    @NotBlank(message = "Password cannot be empty")
//    private String password;
    @NotBlank(message = "Email  cannot be empty")
    private String email;
}
