package com.api.controller;

import com.api.dto.DepartmentDto;
import com.api.dto.ProjectDto;
import com.api.dto.UserDto;
import com.api.dto.UserResponse;
import com.api.entity.UserEntity;
import com.api.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserEntity> createUser(@RequestBody UserDto dto) {
        UserEntity savedUser=userService.saveUser(dto);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<UserEntity>> getAllUser(){
        return ResponseEntity.ok(userService.getAllUser());
    }
    @GetMapping("/{user_id}")
    public ResponseEntity<UserEntity> getById( Long user_id){
        return ResponseEntity.ok(userService.getUserById(user_id));
    }

    @DeleteMapping("/{user_id}")
    public String deleteById(@PathVariable Long user_id) {

          return userService.deleteUser(user_id);
    }
    @GetMapping("/department/{id}")
    public ResponseEntity<UserEntity> getDepartment(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping("/department")
    public ResponseEntity<DepartmentDto>saveDepartment(@RequestBody DepartmentDto dto){
        return ResponseEntity.ok(userService.saveDepartment(dto));
    }

    @DeleteMapping("/department/{id}")
    public  String deleteDepartmentById(@PathVariable Long id){
        userService.deleteDepartmentById(id);
        return "delete successfully";
    }
    @GetMapping("/department")
    public ResponseEntity<List<DepartmentDto>> getAllDepartment(){
        return ResponseEntity.ok(userService.getAllDepartment());
    }

    @GetMapping("/project/{id}")
    public ResponseEntity<ProjectDto>getAllProject(@PathVariable Long id){
        return ResponseEntity.ok(userService.getProjectById(id));
    }

    @GetMapping("/user-department-project/{id}")
    UserResponse geUser(@PathVariable Long id){
        return  userService.getUserByIdU(id);
    }

    @GetMapping("/project")
    public ResponseEntity<List<ProjectDto>> getAllProject(){
        return ResponseEntity.ok(userService.getAllProject());
    }

}
