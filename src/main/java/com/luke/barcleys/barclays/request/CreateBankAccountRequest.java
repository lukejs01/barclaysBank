package com.luke.barcleys.barclays.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateBankAccountRequest {
    @NotBlank(message = "name is required to open an account")
    private String name;
    @NotBlank(message = "account type is required to open an account")
    @Pattern(regexp = "personal")
    private String accountType;
}
