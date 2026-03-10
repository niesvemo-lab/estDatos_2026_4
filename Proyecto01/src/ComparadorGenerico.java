/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nicolas
 */
public class ComparadorGenerico<T extends Comparable<T>> {
    public T mayor(T obj1, T obj2){
        if(obj1.compareTo(obj2) > 0){
            return obj1;
        } else {
            return obj2;
        }
    }
    
    public T menor(T obj1, T obj2){
        if(obj1.compareTo(obj2) < 0){
            return obj1;
        } else {
            return obj2;
        }
    }
}
