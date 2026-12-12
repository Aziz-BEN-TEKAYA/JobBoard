package com.awd.candidat.repository;

import com.awd.candidat.dto.JobDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

// URL configurable : localhost en local, http://job:8082 dans Docker (variable JOB_SERVICE_URL)
@FeignClient(name = "job-service", url = "${job.service.url:http://localhost:8082}")
public interface JobClient {
    @GetMapping("/api/jobs")
    List<JobDto> findAll();
    @GetMapping("/api/jobs/{id}")
    JobDto findById(@PathVariable("id") Long id);
}
