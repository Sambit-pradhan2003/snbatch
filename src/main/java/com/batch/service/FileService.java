package com.batch.service;

import com.batch.exception.FileProcessingException;
import com.batch.utility.FileValidator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@Slf4j
@Service
@AllArgsConstructor
public class FileService {

    private final BatchService batchService;
    private final FileValidator fileValidator;

    private static final String UPLOAD_DIR = "uploads";


    public Map<String, Object> uploadAndProcess(MultipartFile file) {

        log.info("File upload started. File name: {}", file.getOriginalFilename());

        fileValidator.validate(file);

        try {

            File directory = new File(UPLOAD_DIR);

            if (!directory.exists()) {
                directory.mkdirs();
                log.info("Created upload directory: {}", UPLOAD_DIR);
            }


            String filePath = UPLOAD_DIR + "/"
                    + System.currentTimeMillis() + "_"
                    + file.getOriginalFilename();


            Path path = Path.of(filePath);

            Files.write(path, file.getBytes());


            log.info("File saved successfully at: {}", filePath);


            return batchService.process(filePath);


        } catch (Exception e) {

            log.error("File processing failed for file: {}",
                    file.getOriginalFilename(), e);


            throw new FileProcessingException(
                    "Failed to upload/process file: "
                            + file.getOriginalFilename(), e);
        }
    }
}