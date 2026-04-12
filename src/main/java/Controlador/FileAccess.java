package Controlador;


import Modelo.Persona;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author FrancescPerez
 */
public class FileAccess {

    public static void writeFile() {

        String nombreFichero = "personas.txt";
        String fichero = "personas.txt";
        try {
            FileWriter fw = new FileWriter(fichero);
            BufferedWriter bw = new BufferedWriter(fw);
            
            for(Persona p: Controlador.personas)
                bw.write(p.toString());
         
            bw.close();
            System.out.println("Datos escritos correctamente.");

        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
        }
    }
    
    public static void readFile() {
        String fichero = "personas.txt";
        try {
            FileReader fr = new FileReader(fichero);
            BufferedReader br = new BufferedReader(fr);
            String linea;

            while ((linea = br.readLine()) != null) {
                String [] datos = linea.split("\t");
                Controlador.personas.add(new Persona(datos[0], Integer.parseInt(datos[1]), datos[2]));
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
    
}

