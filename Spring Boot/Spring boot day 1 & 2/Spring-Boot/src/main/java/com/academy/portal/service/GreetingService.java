package com.academy.portal.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String getGreetingMessage() {
        return "Academy Portal IoC service is up and running";
    }
}
