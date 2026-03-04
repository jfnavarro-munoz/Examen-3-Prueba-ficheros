package dto;


import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import controladores.Inicio;

/**
 * Clase encargada de que funciones las opciones de cada menu
 * 
 * @author curro
 */

public class Funcionalidad {

	// creacion de añadir las ventas
	public void añadirVenta() {

		System.out.println("Introduzca importe de la venta: ");
		double importe = Inicio.sc.nextDouble();
		VentaDto nuevaVenta = new VentaDto(importe);

		Inicio.listaVentas.add(nuevaVenta);
		System.out.println("Venta añadida correctamente.");
	}

	// creacion para calcular las ventas diarias
	public void calculoTotal() {
		System.out.println("Introduzca fecha, siga este formato(dd-MM-yyyy):");
		String fechaTexto = Inicio.sc.next();

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate buscarFecha = LocalDate.parse(fechaTexto, formatter);
		double total = 0;
		LocalDateTime primera = null;
		LocalDateTime ultima = null;
		for (VentaDto v : Inicio.listaVentas)
			if (v.getFechaVenta().toLocalDate().equals(buscarFecha)) {
				total += v.getImporte();

				if (primera == null || v.getFechaVenta().isBefore(primera)) {
					primera = v.getFechaVenta();
				}
				if (ultima == null || v.getFechaVenta().isAfter(ultima)) {
					ultima = v.getFechaVenta();
				}
			}
		//logica para mostrarla informacion por consola 
		System.out.println("Total ventas: "+ total+ " euros");
		
			Duration tiempo = Duration.between(primera, ultima);
			long horas=tiempo.toHours();
			long minutos = tiempo.toMinutes();
			long segundos = tiempo.toSeconds();
			System.out.println("Tiempo trasncurrido: " + horas +" horas "+ minutos +" minutos "+ segundos +" segundos ");
		
	
	}
	//creacion para mostrar las ventas del día
	public void mostrarVentas(){
		System.out.println("Introduzca fecha, siga este formato(dd-MM-yyyy):");
		String fechaTexto = Inicio.sc.next();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate buscarFecha = LocalDate.parse(fechaTexto, formatter);
		 List<VentaDto> listaVentasDias = new ArrayList<>();
		  for (VentaDto  v : Inicio.listaVentas) {
			  if(v.getFechaVenta().toLocalDate().equals(buscarFecha)) {
				  listaVentasDias.add(v);
				  System.out.println(v);
			  }
			  //me falta aqui la creacion del fichero
			  
		  }}
	
	public void creacionPedidos(){
		//aqui iria crear pedido para provedores ultimo paso, pero no se hacerlo
		System.out.println("En preparacion..., no disponible actualmente");
	}
}
