package com.batch.service;

import com.batch.exception.BatchProcessingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class BatchService {

    private final JobLauncher jobLauncher;
    private final Job fileProcessingJob;


    public Map<String, Object> process(String filePath) {

        try {

            log.info("Starting batch job for file: {}", filePath);


            JobParameters parameters =
                    new JobParametersBuilder()
                            .addString("filePath", filePath)
                            .addLong("run.id",
                                    System.currentTimeMillis())
                            .toJobParameters();


            JobExecution execution =
                    jobLauncher.run(fileProcessingJob, parameters);


            log.info("Batch job started. Execution Id: {}, Status: {}",
                    execution.getId(),
                    execution.getStatus());


            Map<String, Object> response = new HashMap<>();

            response.put("success", true);
            response.put("jobId", execution.getId());
            response.put("status", execution.getStatus().name());
            response.put("filePath", filePath);


            return response;


        } catch (Exception e) {

            log.error("Batch execution failed for file: {}",
                    filePath, e);


            throw new BatchProcessingException(
                    "Batch execution failed", e);
        }
    }
}