package com.api.feign;

import com.api.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "department-client", url = "${department.service.url}")
public interface DepartmentFeignClient {

    @GetMapping("/{id}")
    DepartmentDto getDepartmentById(@PathVariable Long id);
    @PostMapping
    DepartmentDto saveDepartment(@RequestBody DepartmentDto dto);

    @DeleteMapping("/{id}")
    String deleteDepartment(@PathVariable Long id);

    @GetMapping
    List<DepartmentDto> getAllDepartment();
}