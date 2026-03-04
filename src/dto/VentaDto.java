package dto;

import java.time.LocalDateTime;

import controladores.Inicio;
/**
 * Clase que controla los campos requeridos (datos)
 */
public class VentaDto {
 private static int contadorId =1;

 private int idVenta;
 private LocalDateTime fechaVenta;
 private double importe;

 public VentaDto(double importe) {
	 this.idVenta = contadorId++;
	 this.importe = importe;
	 this.fechaVenta = LocalDateTime.now();
 }
 

//getters
 public int getIdVenta() {
	return idVenta;
}

 public LocalDateTime getFechaVenta() {
	return fechaVenta;
 }

 public double getImporte() {
	return importe;
 }
 
 @Override
public String toString() {
	return "VentaDto [idVenta=" + idVenta + ", fechaVenta=" + fechaVenta + ", importe=" + importe + "]";
}
 
 
	
}
