package com.example.app.model;

public class FormInfo {
    private String intento;

    // Campos que usaremos para la tarea
    private int maxIntentos;
    private int numDigitos;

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

    public String getIntento() {
        return intento;
    }

    public void setIntento(String intento) {
        this.intento = intento;
    }

}
