// File: MultipleOfValidator.java
package org.example.session08.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.session08.service.MultipleOf;

import java.math.BigDecimal;

public class MultipleOfValidator implements ConstraintValidator<MultipleOf, BigDecimal> {

    private long multipleOf;

    @Override
    public void initialize(MultipleOf constraintAnnotation) {
        this.multipleOf = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(BigDecimal value, ConstraintValidatorContext context) {
        // Best Practice Bean Validation: Nếu giá trị là null thì trả về true
        // Để annotation @NotNull xử lý lỗi null
        if (value == null) {
            return true;
        }

        // Không cho phép số âm
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        // Kiểm tra xem có phải bội số của multipleOf không
        BigDecimal divisor = new BigDecimal(multipleOf);
        BigDecimal remainder = value.remainder(divisor);

        return remainder.compareTo(BigDecimal.ZERO) == 0;
    }
}