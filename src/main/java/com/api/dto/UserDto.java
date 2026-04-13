package com.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private long user_id;
    private String user_name;
    private String user_email;
    private long departmentId;
    private long projectId;
}
