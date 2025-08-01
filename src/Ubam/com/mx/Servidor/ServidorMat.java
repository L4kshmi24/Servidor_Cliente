package Ubam.com.mx.Servidor;

import java.net.*;
import java.util.*;
import java.io.*;

public class ServidorMat {
	
	public ServidorMat() {
		
		int puerto= 5001;
		
		try {
			
			ServerSocket socketss= new ServerSocket(puerto);
			System.out.println("Servidor Corriendo");
			while(true) {
				
				Socket socket= socketss.accept();
				
				DataInputStream entrada = new DataInputStream(socket.getInputStream());
				DataOutputStream salida= new DataOutputStream(socket.getOutputStream());
				
				String menu="Elija 1-suma, 2-seno, 3-coseno, 4-raiz";
				
				salida.writeUTF(menu);
				int opcion= entrada.readInt();
				
				System.out.println("opcion elegida: "+opcion);
				
				switch(opcion) {
				
				case 1:
					int cantidad=entrada.readInt();
					double suma=0;
					for(int i=0;i<cantidad;i++) {
						
						double num=entrada.readDouble();
						suma+=num;
						
						System.out.println("La suma es: "+suma);
					}
					salida.writeDouble(suma);
					break;
					
				case 2:
					System.out.println("Seno");
					
					double anguloseno=entrada.readDouble();
					double seno=Math.sin(Math.toRadians(anguloseno));
					salida.writeDouble(seno);
					break;
					
				case 3:
					System.out.println("Coseno");
					double angulocoseno=entrada.readDouble();
					double cos=Math.cos(Math.toRadians(angulocoseno));
					salida.writeDouble(cos);
					break;
					
				case 4: 
					System.out.println("Raiz Cuadrada");}
				double num=entrada.readDouble();
				if(num<0) {
					System.out.println("El numero es negativo");
				} else {
					double raiz= Math.sqrt(num);
					salida.writeDouble(raiz);
				
				}
				
				 
			}
				
		
			
		}
			catch(Exception e) {
			System.out.println("..Desconectado..");}
		}
		
		public static void main(String[] args) {
			new ServidorMat();
		}
	}