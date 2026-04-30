package com.luke.barcleys.barclays.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateTransactionRequest {
    @NotNull
    @DecimalMin("0.0")
    private Double amount;
    @Pattern(regexp = "GBP")
    private String currency;
    @NotEmpty
    private String type;
    private String reference;
}
