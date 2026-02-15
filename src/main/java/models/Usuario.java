/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;

/**
 *
 * @author luisb
 */
public class Usuario {
    private String nombre;
    private String correo;
    private String password;
    private String pseudonimo;
    private String estado;
    private String tipoCuenta;
    private LocalDate dob;
    private boolean aceptarTerminos;

    public Usuario(String nombre, String correo, String password, String pseudonimo, String estado, String tipoCuenta, LocalDate dob, boolean aceptarTerminos) {
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        this.pseudonimo = pseudonimo;
        this.estado = estado;
        this.tipoCuenta = tipoCuenta;
        this.dob = dob;
        this.aceptarTerminos = aceptarTerminos;
    }

    public Usuario() {
    }
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPseudonimo() {
        return pseudonimo;
    }

    public void setPseudonimo(String pseudonimo) {
        this.pseudonimo = pseudonimo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public boolean isAceptarTerminos() {
        return aceptarTerminos;
    }

    public void setAceptarTerminos(boolean aceptarTerminos) {
        this.aceptarTerminos = aceptarTerminos;
    }
}
