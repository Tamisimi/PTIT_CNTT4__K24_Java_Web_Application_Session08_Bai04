package org.example.session08.service;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.session08.validator.MultipleOfValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MultipleOfValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOf {

    String message() default "Số tiền phải là bội số của 10.000 VNĐ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    // Giá trị bội số (mặc định là 10.000)
    long value() default 10000;
}