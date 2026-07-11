package com.batch.utility;

import com.batch.exception.FileValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Component
public class FileValidator {

    private static final long MAX_FILE_SIZE = 500 * 1024 * 1024;


    public void validate(MultipartFile file) {

        log.info("Validating uploaded file");


        if (file == null || file.isEmpty()) {

            log.error("File validation failed: file is empty");

            throw new FileValidationException(
                    "File is empty");
        }


        if (file.getSize() > MAX_FILE_SIZE) {

            log.error("File validation failed: file size exceeded. Size: {}",
                    file.getSize());

            throw new FileValidationException(
                    "File size exceeds maximum limit of 500MB");
        }


        String filename = file.getOriginalFilename();


        if (filename == null ||
                (!filename.toLowerCase().endsWith(".csv")
                        && !filename.toLowerCase().endsWith(".xlsx"))) {

            log.error("File validation failed: unsupported file type {}", filename);

            throw new FileValidationException(
                    "Only CSV and XLSX files are allowed");
        }


        log.info("File validation successful. File: {}", filename);
    }
}