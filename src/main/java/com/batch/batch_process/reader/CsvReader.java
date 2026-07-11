package com.batch.batch_process.reader;

import com.batch.entity.Product;
import com.batch.exception.FileProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class CsvReader {


    @Bean
    @StepScope
    public FlatFileItemReader<Product> productReader(
            @Value("#{jobParameters['filePath']}") String filePath) {


        log.info("CSV reader started for file: {}", filePath);


        try {

            return new FlatFileItemReaderBuilder<Product>()
                    .name("productCsvReader")
                    .resource(new FileSystemResource(filePath))
                    .delimited()
                    .delimiter(",")
                    .names(
                            "productCode",
                            "name",
                            "price",
                            "description",
                            "status",
                            "category"
                    )
                    .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
                        setTargetType(Product.class);
                    }})
                    .build();


        } catch (Exception e) {

            log.error("Failed to create CSV reader for file: {}",
                    filePath, e);

            throw new FileProcessingException(
                    "Unable to read CSV file", e);
        }
    }
}