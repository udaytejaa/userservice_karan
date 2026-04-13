package com.api.service;

import com.api.dto.DepartmentDto;
import com.api.dto.ProjectDto;
import com.api.dto.UserDto;
import com.api.dto.UserResponse;
import com.api.entity.UserEntity;
import com.api.feign.DepartmentFeignClient;
import com.api.feign.ProjectFeignClient;
import com.api.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Collections;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
   public UserEntity saveUser(UserDto dto){
       UserEntity user=new UserEntity();
       user.setUser_name(dto.getUser_name());
       user.setUser_email(dto.getUser_email());
       user.setDepartmentId(dto.getDepartmentId());
       user.setProjectId(dto.getProjectId());
       return userRepo.save(user);
   }

   public List<UserEntity> getAllUser(){
       return  userRepo.findAll();
   }

   public UserEntity getUserById(Long id){
       return userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
   }

   public String deleteUser(@PathVariable Long id){
        userRepo.deleteById(id);
        return "User deleted successfully";
   }

  //for Department
   @Autowired
   private DepartmentFeignClient departmentFeignClient;
    public DepartmentDto saveDepartment(DepartmentDto dto){
        return departmentFeignClient.saveDepartment(dto);
    }

    public String deleteDepartmentById(Long id){
        return  departmentFeignClient.deleteDepartment(id);
    }


    public List<DepartmentDto> getAllDepartment(){
        return  departmentFeignClient.getAllDepartment();
    }

    public List<ProjectDto> getAllProject(){
        return projectFeignClient.getAllProject();
    }


    @Autowired
    private ProjectFeignClient projectFeignClient;
    public ProjectDto getProjectById(Long id){
        return projectFeignClient.getProjectById(id);
    }

    public UserResponse getUserByIdU(Long id){


        UserEntity user=userRepo.findById(id).orElse(null);

        assert user != null;
        DepartmentDto department=departmentFeignClient.getDepartmentById(user.getDepartmentId());

        ProjectDto project =projectFeignClient.getProjectById(user.getProjectId());

        UserResponse response=new UserResponse();

        response.setUser(user);
        response.setDepartment(department);
        response.setProject(project);

        return response;

    }
}
