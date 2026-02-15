/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorios;

import java.util.HashMap;
import java.util.Map;
import models.Usuario;

/**
 *
 * @author luisb
 */
public class UsuarioDB {
    private static Map<String, Usuario> usuarios = new HashMap<>();
    
    public static void registrar(Usuario usuario) {
        usuarios.put(usuario.getCorreo(), usuario);
    }
    
    public static boolean autenticar(String correo, String password) {
        if(!usuarios.containsKey(correo)) {
            return false;
        }
        
        return usuarios.get(correo).getPassword().equals(password); 
    }
    
    public static boolean existeCorreo(String correo) {
        return usuarios.containsKey(correo);
    } 
    
    
}
