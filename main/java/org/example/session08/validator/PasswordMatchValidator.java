// File: PasswordMatchValidator.java
package org.example.session08.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.session08.service.PasswordMatch;

import java.lang.reflect.Field;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, Object> {

    private String passwordField;
    private String confirmPasswordField;

    @Override
    public void initialize(PasswordMatch constraintAnnotation) {
        this.passwordField = constraintAnnotation.passwordField();
        this.confirmPasswordField = constraintAnnotation.confirmPasswordField();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // Để các annotation khác xử lý
        }

        try {
            // Lấy giá trị của 2 trường bằng Reflection (an toàn)
            Field passwordFld = value.getClass().getDeclaredField(passwordField);
            Field confirmFld = value.getClass().getDeclaredField(confirmPasswordField);

            passwordFld.setAccessible(true);
            confirmFld.setAccessible(true);

            String password = (String) passwordFld.get(value);
            String confirmPassword = (String) confirmFld.get(value);

            // Best practice: Dùng Objects.equals() để tránh NullPointerException
            // Trường hợp cả hai đều null hoặc một null một không đều coi là không khớp
            boolean isValid = java.util.Objects.equals(password, confirmPassword);

            if (!isValid) {
                // Tắt violation mặc định và thêm lỗi cụ thể vào trường confirmPassword
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                        .addPropertyNode(confirmPasswordField)
                        .addConstraintViolation();
            }

            return isValid;

        } catch (Exception e) {
            // Trường hợp reflection lỗi (rất hiếm)
            return false;
        }
    }
}