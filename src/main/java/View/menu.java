package View;

import java.util.Scanner;

public class menu {

    private Scanner scannerS;
    private Scanner scannerI;

    public void menuInicial() {
        System.out.println("#####       BIENVENIDO A NUESTRO SISTEMA      #####");
        System.out.println("""
                                *****************************************************
                                                 GESTION DE PRODUCTOS
                                  *****************************************************
                                  1. Listar productos
                                  2. Agregar productos
                                  3. Actualizar productos
                                  4. Eliminar productos
                                  5. Volver
                                  *****************************************************
                               """);

        System.out.println("Ingrese el numero de la opcion:   ");
        int opcionInicial = scannerI.nextInt();
        
        
        
    }
    
    
    
    
}
