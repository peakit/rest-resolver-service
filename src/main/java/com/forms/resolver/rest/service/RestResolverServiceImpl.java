package com.forms.resolver.rest.service;

import com.forms.resolver.rest.dto.FieldResolutionRequest;
import com.forms.resolver.rest.dto.FieldResolutionResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Implementation of REST Resolver Service
 * Mocks calls to upstream REST systems
 */
@Slf4j
@Service
public class RestResolverServiceImpl implements RestResolverService {

    /**
     * Mock customer data source (represents data from upstream Customer System)
     */
    private static final Map<String, Map<String, String>> CUSTOMER_DATABASE = new HashMap<>();

    static {
        // Mock customer records
        Map<String, String> customer1 = new HashMap<>();
        customer1.put("FIRST_NAME", "John");
        customer1.put("LAST_NAME", "Doe");
        customer1.put("EMAIL", "john.doe@example.com");
        customer1.put("INSURER.AGE", "30");
        customer1.put("CUSTOMER.MARITAL_STATUS", "married");
        CUSTOMER_DATABASE.put("CUST_001", customer1);

        Map<String, String> customer2 = new HashMap<>();
        customer2.put("FIRST_NAME", "Jane");
        customer2.put("LAST_NAME", "Smith");
        customer2.put("EMAIL", "jane.smith@example.com");
        customer2.put("AGE", "15");
        CUSTOMER_DATABASE.put("CUST_002", customer2);

        Map<String, String> customer3 = new HashMap<>();
        customer3.put("FIRST_NAME", "Robert");
        customer3.put("LAST_NAME", "Johnson");
        customer3.put("EMAIL", "robert.johnson@example.com");
        customer3.put("AGE", "66");
        CUSTOMER_DATABASE.put("CUST_003", customer3);
    }

    @Override
    public FieldResolutionResponse resolveField(FieldResolutionRequest request) {
        log.info("Resolving customer field with fieldName: {} for resourceId: {}", 
            request.getFieldName(), request.getResourceId());

        String fieldName = request.getFieldName();
        String resourceId = request.getResourceId();

        // Mock call to upstream Customer System via REST
        Map<String, String> customerData = fetchFromCustomerSystem(resourceId);

        if (customerData == null) {
            log.warn("Customer not found: {}", resourceId);
            return FieldResolutionResponse.builder()
                    .success(false)
                .message("Customer not found: " + resourceId)
                    .fieldName(fieldName)
                    .build();
        }

        String value = customerData.get(fieldName);
        if (value == null) {
            log.warn("Field {} not found for customer {}", fieldName, resourceId);
            return FieldResolutionResponse.builder()
                    .success(false)
                .message(String.format("Field %s not found for customer %s", fieldName, resourceId))
                    .fieldName(fieldName)
                    .build();
        }

        log.info("Successfully resolved field {} to value: {}", fieldName, value);
        return FieldResolutionResponse.builder()
                .success(true)
                .message("Field resolved successfully")
                .fieldName(fieldName)
                .value(value)
                .build();
    }

    /**
     * Mock REST call to upstream Customer System
     * In real implementation, this would invoke REST API of Customer System
     */
    private Map<String, String> fetchFromCustomerSystem(String resourceId) {
        log.debug("Mock REST call to Customer System for resourceId: {}", resourceId);
        
        // Simulate REST API call delay
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Return mock customer data
        return CUSTOMER_DATABASE.getOrDefault(resourceId, null);
    }
}
