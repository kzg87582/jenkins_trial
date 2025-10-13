package com.allen.jenkins_trial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JenkinsTrialApplication {

    public static void main(String[] args) {
        SpringApplication.run(JenkinsTrialApplication.class, args);

        System.out.println("From the Repo");
    }
}
