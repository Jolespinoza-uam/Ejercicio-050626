package org.example.Anotaciones;


public @interface Novacio {

    String message() default "El nombre del empleado no puede estar vacio";
}
