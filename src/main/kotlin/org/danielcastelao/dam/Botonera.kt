package org.danielcastelao.dam

import org.danielcastelao.dam.Estados.*

class Botonera {
    fun nivel_0(estados: Estados) {
        when(estados) {
            is Idle -> {
                if (estados.nivel == 0) {
                    println("El ascensor ya está en Av. G. Barbón")
                }
                else if (estados.nivel == 1) {
                    estado_acual = Estados.MovingDOWN
                }
                else if (estados.nivel == 2) {
                    println("El ascensor ya está en movimiento")
                }
                else{
                    println("Error")
                }
            }
            Estados.Error -> println("Error")
            Estados.MovingUP -> println("El ascensor llegó a Av. G. Barbón")
            Estados.MovingDOWN -> println("El ascensor ya está en movimiento")
        }
    }

    fun nivel_1(estados: Estados) {
        when(estados) {
            is Idle -> {
                if (estados.nivel == 1) {
                    println("El ascensor ya está en Plaza de Compostela")
                }
                else if (estados.nivel == 0) {
                    estado_acual = Estados.MovingUP
                }
                else if (estados.nivel == 2) {
                    println("El ascensor ya está en movimiento")
                }
                else{
                    println("Error")
                }
            }
            Estados.Error -> println("Error")
            Estados.MovingDOWN -> println("El ascensor llegó a Plaza de Compostela")
            Estados.MovingUP -> println("El ascensor ya está en movimiento")
        }
    }
}