package controladores;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dto.VentaDto;
import servicios.MenuImplementacion;

/**
 * Clase inicio nos da la entrada a nuestra aplicación
 * 
 * @author curro
 */
public class Inicio {

	public static Scanner sc = new Scanner(System.in);
	public static List<VentaDto> listaVentas = new ArrayList<>();

	/**
	 * Metodo main, clase controladora
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
//Llammamos al menu principal para que aparezca en pantalla
		MenuImplementacion mp = new MenuImplementacion();
		mp.mostrarMenu();

		sc.close();
	}
}