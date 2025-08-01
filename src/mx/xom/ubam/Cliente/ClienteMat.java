package mx.xom.ubam.Cliente;

import java.util.*;
import java.net.*;
import java.io.*;


public class ClienteMat {
	public ClienteMat() {
		try {
			Scanner sc=new Scanner(System.in);
			ServerSocket ss= new ServerSocket(5000);
			Socket miSocket=new Socket("Localhost",5001);
                        
                        
			InputStream is=miSocket.getInputStream();
			DataInputStream dis=new DataInputStream(is);
			System.out.println("Menu: "+dis.readUTF());
			
			System.out.println("Ingrese la opcion elegida: ");
			int op=sc.nextInt();
			
			OutputStream os =miSocket.getOutputStream();
			DataOutputStream dos =new  DataOutputStream(os);
			dos.writeInt(op);
                       
                        switch (op) {
                            case 1:
                              System.out.print("¿Cuántos números desea sumar? ");
                              int cantidad = sc.nextInt();
                              dos.writeInt(cantidad);
                              for (int i = 0; i < cantidad; i++) {
                              System.out.print("Número " + (i + 1) + ": ");
                              double num = sc.nextDouble();
                              dos.writeDouble(num);
                              }
                              break;

                         case 2: case 3: case 4:
                             System.out.print("Ingrese el número: ");
                             double valor = sc.nextDouble();
                             dos.writeDouble(valor);
                             break;
                        }
                        Double resultado=dis.readDouble();
                        System.out.println("Resultado: " + resultado);
			
                        
			Socket miSocket2=ss.accept();

                        
                        
                        
			miSocket.close();
			dos.close();
			miSocket2.close();
			dis.close();
			}catch(Exception e){System.out.println("ERROR");}		
	}
	public static void main(String[] args) {
		new ClienteMat();
	}

}