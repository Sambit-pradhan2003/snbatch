package com.batch.controller;

import com.batch.service.FileService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;


@Slf4j
@RestController
@RequestMapping("/api/csv")
@AllArgsConstructor
public class CsvUploadController {

    private final FileService fileService;
    private static final String UPLOAD_DIR = "uploads";
    private static final long MAX_FILE_SIZE = 500 * 1024 * 1024; // 500 MB

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file) {

        Map<String, Object> response = fileService.uploadAndProcess(file);

        return ResponseEntity.ok(response);
    }



}

