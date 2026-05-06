package org.example;

import jakarta.validation.constraints.NotBlank;
import org.example.Anotaciones.Novacio;

class Empleado{
    @NotBlank(message = "El nombre no puede estar vacio")
    protected  String nombre ;

    protected Double salarioBase;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(Double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public Empleado(String nombre, Double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;


    }



    }


