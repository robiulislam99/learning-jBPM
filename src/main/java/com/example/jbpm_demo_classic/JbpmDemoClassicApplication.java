package com.example.jbpm_demo_classic;

import org.jbpm.kie.services.impl.KModuleDeploymentUnit;
import org.jbpm.services.api.DeploymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class JbpmDemoClassicApplication {

    public static void main(String[] args) {
        SpringApplication.run(JbpmDemoClassicApplication.class, args);
    }

    @Bean
    public CommandLineRunner deployProcess(DeploymentService deploymentService) {
        return args -> {
            KModuleDeploymentUnit unit = new KModuleDeploymentUnit(
                "com.example", "jbpm-demo-classic", "0.0.1-SNAPSHOT");
            deploymentService.deploy(unit);
            System.out.println("Deployed unit: " + unit.getIdentifier());
        };
    }
}