package com.bajaj.bfhl.dto;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record BfhlRequest(
        @NotNull(message = "data is required")
        List<String> data
) {
}
