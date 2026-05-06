package org.example.Anotaciones;

public @interface numeromayorcero {

    String message() default "El salario del empleado no puede ser menor a 150";
}
