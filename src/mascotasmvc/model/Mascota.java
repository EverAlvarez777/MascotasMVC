/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotasmvc.model;

import javax.swing.JOptionPane;

/**
 *
 * @author Acer
 */
public class Mascota {
private String nombre;
private String tipo;
private int nivelHambre;
private int nivelFelicidad;

    public Mascota(String nombre, String tipo, int nivelHambre, int nivelFelicidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivelHambre = nivelHambre;
        this.nivelFelicidad = nivelFelicidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNivelHambre() {
        return nivelHambre;
    }

    public void setNivelHambre(int nivelHambre) {
        this.nivelHambre = nivelHambre;
    }

    public int getNivelFelicidad() {
        return nivelFelicidad;
    }

    public void setNivelFelicidad(int nivelFelicidad) {
        this.nivelFelicidad = nivelFelicidad;
    }

    @Override
    public String toString() {
       return this.nombre;
    }

}
