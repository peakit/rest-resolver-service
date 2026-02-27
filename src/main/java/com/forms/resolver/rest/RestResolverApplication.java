package com.forms.resolver.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * REST Resolver Service Application
 * Resolves REST-based domain fields from upstream systems
 */
@SpringBootApplication
public class RestResolverApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestResolverApplication.class, args);
    }
}
