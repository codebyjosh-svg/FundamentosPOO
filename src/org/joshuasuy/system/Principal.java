package org.joshuasuy.system;
import org.joshuasuy.model.Perro;

public class Principal {
    //main
    public static void main(String[] args) {
        //sout
        System.out.println("Hola mundo estoy en kinal");
        Perro perro1 = new Perro();
        perro1.setNombre("Chuleta");
        System.out.println("El nombre del perro: "+ perro1.getNombre());
    }
}
