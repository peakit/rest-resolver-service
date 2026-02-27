package com.forms.resolver.rest.service;

import com.forms.resolver.rest.dto.FieldResolutionRequest;
import com.forms.resolver.rest.dto.FieldResolutionResponse;

/**
 * Interface for REST field resolution
 */
public interface RestResolverService {
    FieldResolutionResponse resolveField(FieldResolutionRequest request);
}
