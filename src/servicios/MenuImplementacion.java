package servicios;

import controladores.Inicio;

/**
 * Clase para el menu principal
 * @author curro
 */
public class MenuImplementacion {
	  //creacion del menu principal

    public void mostrarMenu() {

        EmpleadoImplementacion ei = new EmpleadoImplementacion();
        GerenciaImplementacion gi = new GerenciaImplementacion();
        
        boolean menuesCerrado = false;

        while (!menuesCerrado) {

            System.out.println("----- MENÚ PRINCIPAL -----");
            System.out.println("1. Menú empleado");
            System.out.println("2. Menú gerencia");
            System.out.println("0. Salir");
            System.out.println("--------------------------");

            byte opcion = Inicio.sc.nextByte();

            switch (opcion) {

                case 1:
                    ei.mostrarMenu();
                    break;

                case 2:
                    gi.mostrarMenu();
                    break;

                case 0:
                	menuesCerrado = true;
                    System.out.println("Aplicación cerrada.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            
       
    }
            }
        }
}