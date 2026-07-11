package com.batch.batch_process.step;

import com.batch.batch_process.listener.ProductSkipListener;
import com.batch.entity.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.SkipListener;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;


@Slf4j
@Configuration
@RequiredArgsConstructor
public class ProductProcessingStep {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;
    private final ProductSkipListener productSkipListener;
    private final ItemReader<Product> productReader;
    private final ItemProcessor<Product, Product> productProcessor;
    private final ItemWriter<Product> productWriter;


    @Bean
    public Step productStep() {

        return new StepBuilder(
                "productProcessingStep",
                jobRepository
        )
                .<Product, Product>chunk(
                        100,
                        transactionManager
                )
                .reader(productReader)
                .processor(productProcessor)
                .writer(productWriter)

                // retry temporary failures
                .faultTolerant()
                .retry(Exception.class)
                .retryLimit(3)

                // skip bad records
                .skip(Exception.class)
                .skipLimit(10)

                .listener(productSkipListener)

                .build();
    }
}