package com.example.jbpm_demo_classic;

import org.jbpm.services.api.ProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProcessController {

    @Autowired
    private ProcessService processService;

    private static final String DEPLOYMENT_ID = "com.example:jbpm-demo-classic:0.0.1-SNAPSHOT";

    @PostMapping("/start-hello")
    public String startHello() {
        Long processInstanceId = processService.startProcess(DEPLOYMENT_ID, "hello");
        return "Started process instance: " + processInstanceId;
    }
}