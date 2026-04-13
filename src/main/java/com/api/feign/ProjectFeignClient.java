package com.api.feign;

import com.api.dto.ProjectDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "project-client", url = "${project.service.url}")
public interface ProjectFeignClient {

    @GetMapping("/{id}")
    ProjectDto  getProjectById(@PathVariable Long id);


    @GetMapping
    List<ProjectDto> getAllProject();
}
