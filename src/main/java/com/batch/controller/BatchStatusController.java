package com.batch.controller;

import com.batch.service.BatchStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/batch")
@RequiredArgsConstructor
public class BatchStatusController {


    private final BatchStatusService batchStatusService;


    @GetMapping("/status/{jobId}")
    public Map<String,Object> getStatus(
            @PathVariable Long jobId) {

        return batchStatusService.getStatus(jobId);
    }

    @GetMapping("/test")
    public String test() {

        return " test complete";
    }

}