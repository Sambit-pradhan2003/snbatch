package com.batch.batch_process.listener;


import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class FileProcessingJobListener implements JobExecutionListener {

    private long startTime;


    @Override
    public void beforeJob(JobExecution jobExecution) {

        startTime = System.currentTimeMillis();

        log.info("Batch job started: {}",
                jobExecution.getJobInstance().getJobName());

        log.info("Parameters: {}",
                jobExecution.getJobParameters());
    }


    @Override
    public void afterJob(JobExecution jobExecution) {

        long duration =
                System.currentTimeMillis() - startTime;


        if (jobExecution.getStatus() == BatchStatus.COMPLETED) {

            log.info("Batch job completed successfully. Duration: {} ms",
                    duration);

        } else {

            log.error("Batch job failed. Status: {}, Duration: {} ms",
                    jobExecution.getStatus(),
                    duration);


            jobExecution.getAllFailureExceptions()
                    .forEach(error ->
                            log.error("Failure reason: ",
                                    error));
        }
    }
}