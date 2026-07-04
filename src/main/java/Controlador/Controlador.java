/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Persona;
import Modelo.PersonaException;
import java.util.ArrayList;


/**
 *
 * @author FrancescPerez
 */
public class Controlador {
    
    static final public ArrayList<Persona> personas = new ArrayList<>();
    
    public static Persona getPersonaByName(String name) throws PersonaException{
        if(personas.contains(new Persona(name))){
            return personas.get(personas.indexOf(new Persona(name)));
        }else{
            throw new PersonaException(name + " no existe en la base de datos");
        }
    }
    
    public static void registrarPersona(Persona p) throws PersonaException{
        if(!personas.contains(p)){
            personas.add(p);
        }else{
            throw new PersonaException(p.getNombre() + " ya existe en la base de datos");
        }
    }
    
    public static void borrarPersona(Persona p) throws PersonaException{
        if(!personas.contains(p)){
            throw new PersonaException(p.getNombre() + " NO existe en la base de datos");
        }else{
            personas.remove(p);
        }
    }
    
}
