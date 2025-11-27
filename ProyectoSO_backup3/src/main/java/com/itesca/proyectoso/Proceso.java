/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.itesca.proyectoso;

import java.util.Objects;

/**
 *
 * @author Mario
 */
public class Proceso {
    private String pid;
    private int llegada;
    private int rafaga;
    private int inicio;
    private int terminacion;
    private int espera;
    private int retorno;
    private int respuesta;
    private int restante;
    private String estado;
    
    public Proceso(){}
    
    public Proceso(String pid, int llegada, int rafaga){
        this.pid = pid;
        this.llegada = llegada;
        this.rafaga = rafaga;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public int getLlegada() {
        return llegada;
    }

    public void setLlegada(int llegada) {
        this.llegada = llegada;
    }

    public int getRafaga() {
        return rafaga;
    }

    public void setRafaga(int rafaga) {
        this.rafaga = rafaga;
    }

    public int getInicio() {
        return inicio;
    }

    public void setInicio(int inicio) {
        this.inicio = inicio;
    }

    public int getTerminacion() {
        return terminacion;
    }

    public void setTerminacion(int terminacion) {
        this.terminacion = terminacion;
    }

    public int getEspera() {
        return espera;
    }

    public void setEspera(int espera) {
        this.espera = espera;
    }

    public int getRetorno() {
        return retorno;
    }

    public void setRetorno(int retorno) {
        this.retorno = retorno;
    }

    public int getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(int respuesta) {
        this.respuesta = respuesta;
    }

    public String getEstado() {
        return estado;
    }

    public int getRestante() {
        return restante;
    }

    public void setRestante(int restante) {
        this.restante = restante;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }

    
    @Override
    public String toString() {
        return "Proceso{" + "pid=" + pid + ", llegada=" + llegada + ", rafaga=" + rafaga + ", inicio=" + inicio + ", terminacion=" + terminacion + ", espera=" + espera + ", retorno=" + retorno + ", respuesta=" + respuesta + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 11 * hash + Objects.hashCode(this.pid);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Proceso other = (Proceso) obj;
        return Objects.equals(this.pid, other.pid);
    }
    
}
