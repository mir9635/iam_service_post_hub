package com.post_hub.iam_service.model.request.user;


import com.post_hub.iam_service.model.enums.UserSoftField;
import lombok.Data;

import java.io.Serializable;

@Data
public class UserSearchRequest implements Serializable {
    private String username;
    private String password;
    private String email;
    private String registrationStatus;

    private Boolean deleted;
    private String keyword;
    private UserSoftField sortField;
}
