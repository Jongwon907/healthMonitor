package com.example.health_monitor.user.validation.phone_number;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = PhoneNumberValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPhoneNumber {
    String message() default "올바른 휴대폰 번호 형식이 아닙니다.";
    Class<?>[] groups() default { };
    Class<? extends Payload>[] payload() default { };
    String regexp() default "^010-\\d{4}-\\d{4}$";
}
