package com.sri.citibanksystem.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private static final Logger log = LoggerFactory.getLogger(HealthController.class);

    @GetMapping("/health")
    public String health() {

        String response = "CitiBank System is up and running!";

        log.info("Health check endpoint accessed");
        log.info("Response sent: {}", response);

        return response;
    }}