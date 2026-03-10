
import java.time.LocalDate;
import java.time.Period;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nicolas
 */
public class Estudiante implements Comparable<Estudiante> {
    private String nombre, codigo;
    private int semestre, creditosAprobados;
    private LocalDate fechaIngreso, fechaNacimiento;

    public Estudiante(String nombre, String codigo, int semestre, int creditosAprobados, LocalDate fechaIngreso, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.semestre = semestre;
        this.creditosAprobados = creditosAprobados;
        this.fechaIngreso = fechaIngreso;
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public int getEdad(){
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public int getSemestre() {
        return semestre;
    }

    public int getCreditosAprobados() {
        return creditosAprobados;
    }

    @Override
    public int compareTo(Estudiante otro) {
        if(this.semestre != otro.semestre){
            return this.semestre - otro.semestre;
        }
        
        if(this.creditosAprobados != otro.creditosAprobados){
            return this.creditosAprobados - otro.creditosAprobados;
        }
        
        return this.getEdad() - otro.getEdad();
    }

    @Override
    public String toString() {
        return nombre + " | Semestre: " + semestre + 
                " | Créditos: " + creditosAprobados + 
                " | Edad: " + getEdad();
    }
}

    


