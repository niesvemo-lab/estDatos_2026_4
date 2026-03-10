
import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Nicolas
 */
public class MainEstudiante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Estudiante e1 = new Estudiante(
                "Ana", "A001", 5, 80,
                LocalDate.of(2022, 1, 15),
                LocalDate.of(2003, 5, 10));
        
        Estudiante e2 = new Estudiante(
                "Luis", "A002", 5, 70,
                LocalDate.of(2022, 1, 15),
                LocalDate.of(2004, 3, 20));
        
        Estudiante e3 = new Estudiante(
                "Carlos", "A003", 5, 80,
                LocalDate.of(2022, 1, 15),
                LocalDate.of(2002, 8, 5));
        
        ComparadorGenerico<Estudiante> comparador = new ComparadorGenerico<>();
        
        System.out.println("Comparando Ana y Luis:");
        System.out.println("Mayor: " + comparador.mayor(e1, e2));
        
        System.out.println("\nComparando Ana y Carlos:");
        System.out.println("Mayor: " + comparador.mayor(e1, e3));
        
        System.out.println("\nComparando Luis y Carlos:");
        System.out.println("Menor: " + comparador.menor(e2, e3));
    }
    
}
