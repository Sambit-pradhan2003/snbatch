package com.batch.service;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.explore.JobExplorer;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class BatchStatusService {

    private final JobExplorer jobExplorer;


    public Map<String, Object> getStatus(Long jobId) {


        JobExecution execution =
                jobExplorer.getJobExecution(jobId);


        if (execution == null) {

            return Map.of(
                    "success", false,
                    "message", "Job not found"
            );
        }


        return Map.of(
                "success", true,
                "jobId", execution.getId(),
                "status", execution.getStatus().name(),
                "exitStatus", execution.getExitStatus().getExitCode(),
                "startTime", execution.getStartTime(),
                "endTime", execution.getEndTime()
        );
    }
}