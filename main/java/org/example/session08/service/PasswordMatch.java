// File: PasswordMatch.java
package org.example.session08.service;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.session08.validator.PasswordMatchValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordMatchValidator.class)
@Target({ElementType.TYPE})        // Quan trọng: áp dụng ở mức Class
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordMatch {

    String message() default "Mật khẩu và xác nhận mật khẩu không khớp";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    // Tên các trường cần so sánh (có thể tùy chỉnh sau)
    String passwordField() default "password";
    String confirmPasswordField() default "confirmPassword";
}