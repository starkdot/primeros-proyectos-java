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


public class Timer extends Thread{ //Hereda de la clase Thread
	
	private int minutos = 0, segundos = 0;
	
	@Override
	
	 /**
	  * Método obligado a implementar porque thread implementa
	  * la interfaz Runnable cuyo método void obligado es run()
	  * */
	
		public void run(){
		ejecutar();
		
	}
		
	public void ejecutar() {
	    try {
	        while (true) {
	            segundos++;

	            if (segundos == 60) {
	                segundos = 0;
	                minutos++;
	            }

	            System.out.println("Tiempo: " + String.format("%02d:%02d", minutos, segundos));
	            Thread.sleep(1000);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* Creando objeto de tipo timer*/
		
		Timer timer = new Timer();
		timer.start(); //Método run de la clase Thread
	}

}
