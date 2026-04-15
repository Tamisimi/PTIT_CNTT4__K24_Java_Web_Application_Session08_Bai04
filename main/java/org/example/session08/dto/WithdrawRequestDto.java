// File: WithdrawRequestDto.java
package org.example.session08.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.example.session08.service.MultipleOf;
import java.math.BigDecimal;

public class WithdrawRequestDto {

    @NotNull(message = "Số tiền rút không được để trống")
    @Min(value = 50000, message = "Số tiền rút tối thiểu là 50.000 VNĐ")
    @MultipleOf(value = 10000,
            message = "Số tiền phải là bội số của 10.000 VNĐ (ví dụ: 50.000, 60.000, 150.000...)")
    private BigDecimal withdrawAmount;

    // Getter và Setter
    public BigDecimal getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(BigDecimal withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}