/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.itesca.proyectoso;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author Mario
 */
public class Planificador {
    ArrayList<Proceso> procesos;
    
    public Planificador(){
        procesos = new ArrayList<>();
    }
    
    public void agregar_proceso(Proceso p){
        procesos.add(p);
    }
    
    
    public void SRTF(){
    int tiempo_limite = 0;
    ArrayList<Proceso> llegados = new ArrayList<>();
    ArrayList<String> ejecutados = new ArrayList<>();
    Map<String, Integer> restos = new HashMap<>();

    // Inicialización
    for (Proceso p : procesos) {
        tiempo_limite += p.getRafaga();
        restos.put(p.getPid(), p.getRafaga());
    }

    String siguiente = null;
    int completados = 0;

    for (int t = 0; t < tiempo_limite; t++) {
        System.out.println("Tiempo = " + t);

        // 1) Llegadas en t
        for (Proceso p : procesos) {
            if (p.getLlegada() == t) {
                System.out.println("Llegó " + p);
                llegados.add(p);
            }
        }

        // 2) Elegir proceso (si hay listos)
        siguiente = siguiente_SRTF(llegados, restos);
//        if (siguiente == null) {
//            // CPU ociosa en este tick
//            ejecutados.add("idle");
//            dormir(500);
//            continue;
//        }

        // 3) Ejecutar 1 unidad
        restos.put(siguiente, restos.get(siguiente) - 1);
        ejecutados.add(siguiente);

        // 4) ¿Terminó?
        if (restos.get(siguiente) == 0) {
            // remover de listos
            for (int i = 0; i < llegados.size(); i++) {
                if (llegados.get(i).getPid().equals(siguiente)) {
                    llegados.remove(i);
                    i--; // importante para no saltarse elementos
                }
            }

            completados++;
            // opcional: remover del mapa para evitar confusiones
            // restos.remove(siguiente);
            // recalcular siguiente en el próximo tick
        }

            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                System.getLogger(Planificador.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

        // 5) Corte anticipado
        if (completados == procesos.size()) {
            System.out.println("Todos completados en t = " + (t + 1));
            break;
        }
    }

    System.out.println("Orden de ejecución:");
    System.out.println(ejecutados);
    }
    
    public String siguiente_SRTF(ArrayList<Proceso> llegados, Map<String, Integer> restos){
//        System.out.println("llegados");
//        System.out.println(restos);
        int min = restos.get(llegados.get(0).getPid());
        String minimo = llegados.get(0).getPid();
        
        for (Proceso llegado : llegados) {
            if(restos.get(llegado.getPid()) < min){
                minimo = llegado.getPid();
                min = restos.get(llegado.getPid());
            }
        }
        
        return minimo;
        
      
    } 
}
