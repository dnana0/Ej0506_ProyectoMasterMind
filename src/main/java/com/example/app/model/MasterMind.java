package com.example.app.model;

import java.util.ArrayList;

public class MasterMind {
    private String numeroSecreto;
    private ArrayList<Intento> listaIntentos;
    private EstadoJuego estadoJuego;
    public static final int TAM_NUMERO = 4;
    public static final int MAX_INTENTOS = 10;

    // Variables que usaremos para la tarea
    private int maxIntentos;
    private int numDigitos;

    public MasterMind() {
        listaIntentos = new ArrayList<>();
    }

    // Getters y Setters
    public int getNumDigitos(){
        return numDigitos;
    };

    public void setNumDigitos(int num){
        numDigitos = num;
    };

    public int getMaxIntentos(){
        return maxIntentos;
    };

    public void setMaxIntentos(int num){
        maxIntentos = num;
    };




    public String getNumeroSecreto() {
        return numeroSecreto;
    }

    public void setNumeroSecreto(String numeroSecreto) {
        this.numeroSecreto = numeroSecreto;
    }

    public ArrayList<Intento> getListaIntentos() {
        return listaIntentos;
    }

    public void setListaIntentos(ArrayList<Intento> listaIntentos) {
        this.listaIntentos = listaIntentos;
    }

    public EstadoJuego getEstadoJuego() {
        return estadoJuego;
    }

    public void setEstadoJuego(EstadoJuego estadoJuego) {
        this.estadoJuego = estadoJuego;
    }

}
