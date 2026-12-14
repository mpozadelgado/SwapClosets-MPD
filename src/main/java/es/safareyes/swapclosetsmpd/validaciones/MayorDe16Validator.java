package es.safareyes.swapclosetsmpd.validaciones;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class MayorDe16Validator implements ConstraintValidator<MayorDe16, LocalDate> {

    @Override
    public boolean isValid(LocalDate fechaNacimiento, ConstraintValidatorContext contexto) {
        if (fechaNacimiento == null) {
            return true;
        }
        return !fechaNacimiento.plusYears(16).isAfter(LocalDate.now());
    }
}
