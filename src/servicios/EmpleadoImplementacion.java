package servicios;

import controladores.Inicio;
import dto.Funcionalidad;


/**
 * Clase para el menu empleado
 * 
 * @author curro
 */

public class EmpleadoImplementacion {
	Funcionalidad f = new Funcionalidad();
	// creacion del menu empleado
	public void mostrarMenu() {

		boolean menuesCerrado = false;

		while (!menuesCerrado) {

			System.out.println("----- MENÚ EMPLEADO -----");
			System.out.println("1. Añadir venta");
			System.out.println("2. Calcular total ventas día");
			System.out.println("0. Volver");
			System.out.println("--------------------------");

			byte opcion = Inicio.sc.nextByte();

			switch (opcion) {

			case 1:
				f.añadirVenta();
				break;

			case 2:
				f.calculoTotal();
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