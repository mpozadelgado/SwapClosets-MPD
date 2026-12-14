package es.safareyes.swapclosetsmpd.validaciones;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MayorDe16Validator.class)
public @interface MayorDe16 {

    String message() default "Debes tener al menos 16 años";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
