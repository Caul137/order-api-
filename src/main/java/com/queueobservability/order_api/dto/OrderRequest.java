package com.queueobservability.order_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record OrderRequest
        (@NotBlank(message =  "produto requerido")
         String product, @NotNull @Min(1)
        Integer quantity)
{}

