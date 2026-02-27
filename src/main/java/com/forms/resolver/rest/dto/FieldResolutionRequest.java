package com.forms.resolver.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request to resolve a REST field
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FieldResolutionRequest {
    private String fieldName;
    private String resourceId;
}
