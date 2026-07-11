package com.batch.batch_process.job;

import com.batch.batch_process.listener.FileProcessingJobListener;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class FileProcessingJob {

    private final JobRepository jobRepository;
    private final Step productProcessingStep;
    private final FileProcessingJobListener jobListener;


    @Bean
    public Job productFileProcessingJob() {

        return new JobBuilder(
                "fileProcessingJob",
                jobRepository
        )
                .listener(jobListener)
                .start(productProcessingStep)
                .build();
    }
}