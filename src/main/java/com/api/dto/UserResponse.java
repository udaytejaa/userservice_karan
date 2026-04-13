package com.api.dto;

import com.api.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private UserEntity user;
    private DepartmentDto department;
    private ProjectDto project;
}
