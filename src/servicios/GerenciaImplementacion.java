package servicios;

import controladores.Inicio;
import dto.Funcionalidad;
/**
 * Clase para el menu Gerencia
 * @author curro
 */
public class GerenciaImplementacion {

	  //creacion del menu gerencia

    public void mostrarMenu() {
    	Funcionalidad f = new Funcionalidad();

        boolean menuesCerrado = false;

        while (!menuesCerrado) {

            System.out.println("----- MENÚ GERENCIA -----");
            System.out.println("1. Mostrar ventas del día");
            System.out.println("2. Crear pedido proveedor");
            System.out.println("0. Volver");
            System.out.println("--------------------------");

            byte opcion = Inicio.sc.nextByte();

            switch (opcion) {

                case 1:
                 f.mostrarVentas();                  
              
                    break;

                case 2:
                	f.creacionPedidos();
                	break;

                case 0:
                	menuesCerrado = true;
                    break;

                default:
                    System.out.println("Opción no válida.");
                    
            }
            }
        } 
    
}