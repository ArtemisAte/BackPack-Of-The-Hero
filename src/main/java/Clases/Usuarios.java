/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author Athenea
 */
public class Usuarios {

   String name;
   String password;

    public Usuarios() {
        this.name= "";
        this.password = "";
    }
    public Usuarios(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
   
    public static void crearUsuario(String name, String password){
        Usuarios nuevo = new Usuarios(name, password);
       	try(BufferedWriter br = new BufferedWriter(new FileWriter(new File("Recursos/registroUsuario.txt"), true))){
			//guardar usuario y contrasena
			br.append(nuevo.getName()+";"+nuevo.getPassword());
                        br.newLine();
    	} catch (IOException e) {
    		System.out.println("No se pudo crear el usuario");
			e.printStackTrace();
		}
}
    public static boolean buscarUsuario(String name, String password) {
        try(BufferedReader br = new BufferedReader(new FileReader("Recursos/registroUsuario.txt"))){
            String linea;
            while((linea=br.readLine()) != null){
                if (linea.equals(name + ";" + password)) {
                    return true;
                }
            }    
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null, "Usuario no encontrado", "ERROR", 0);
        }
        
        return false;
    }
}