/*
 * ============================================================
 *  Proyecto     : Cronómetro en Java
 *  Archivo      : Timer.java
 *  Autor        : Daniel S. P. (starkdot)
 *  GitHub       : https://github.com/starkdot/primeros-proyectos-java
 *  Fecha        : 2026-12-06
 *  Basado en    : Proyecto "Timer en java" de sail3
 *                 https://gist.github.com/sail3/4aefe556532e6380cf78
 *  Descripción  : Programa que simula un cronómetro con
 *                 formato MM:SS usando hilos (Thread).
 *  Versión      : 1.0
 * ============================================================
 */

import java.util.Scanner;

public class TarifaElectrica {
	
	final static double DIAS_SEMANA = 7;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("REGISTRO SEMANAL DE CONSUMO ELECTRICO");
		
		double costoKwh = costoKwh (sc);
		
		double total = consumoSemanal(sc); 
		
		System.out.println();
		
		System.out.println("RESULTADOS");
		
		resultados(costoKwh, total);
		
		
	}
	
	/** MÉTODOS **/
	
	//Método para obtener el costo por kWh
	static double costoKwh (Scanner sc) {
		
		double costoKwh=0;
		
		do {
			System.out.print("Ingresa el costo por kWh en tu ciudad: ");
			
			costoKwh = sc.nextDouble();
			
			if (costoKwh <= 0) {
				System.out.println("El costo debe ser mayor a 0");
			}
			
		}while (costoKwh<=0);
		
		return costoKwh;
	}
	
	//Método para calcular el consumo semanal
	static double consumoSemanal (Scanner sc) {
		
		double [] consumo = new double [7];
		double total=0;
		
		
		for (int i=0; i<consumo.length;i++) {
				
			do {
	            System.out.print("Ingresa el consumo del día " + (i + 1) + " en kWh: ");
	            consumo[i] = sc.nextDouble();
	            if (consumo[i] <= 0) {
	                System.out.println("El consumo debe ser mayor a 0. Intenta de nuevo.");
	            }
	        } while (consumo[i] <= 0);
		}
			
		for (double e:consumo) {
			total += e;
		}
		
		return total;
	}
	
	//Método que imprime los resultados en pantalla
	static void resultados (double costoKwh, double total) {
		System.out.printf("Consumo total semanal: %.2f kWh %n", total);
		System.out.printf("Promedio de consumo diario: %.2f kWh %n", (total/DIAS_SEMANA));
		System.out.printf("Costo por kWh: $%.2f %n", costoKwh);
		System.out.printf("Importe estimado a pagar: $%.2f %n", (total*costoKwh));
	}

}
