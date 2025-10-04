/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.deber;
import java.io.*;
/**
 *
 * @author domen_mxojouo
 */
public class DEBER {

   public static void main(String[] args) {
 try {
BufferedReader lector = new 
BufferedReader(new FileReader("datos.txt"));
String linea;
while ((linea = lector.readLine()) != null) {
System.out.println("Línea: " + linea);
}
lector.close();
} catch (IOException e) {
System.out.println("Error leyendo archivo: " + e.getMessage());
}
}
    
}
