package com.demo.datapilot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/ping")
public class PingController {

    @GetMapping("/")
    public ResponseEntity<String> ping() {
        log.info("ping called");
        return ResponseEntity.ok().body("Pong");
    }
}
