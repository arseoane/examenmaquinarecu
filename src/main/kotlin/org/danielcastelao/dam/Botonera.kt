package org.danielcastelao.dam

class Botonera {
    fun nivel_0(estados: Estados) {
        when(estados) {
            Estados.Idle -> {
                if(nivel_actual == 0) {
                    println("Ya estás en Av. G. Barbón")
                }
                else if (nivel_actual == 1) {
                    estado_acual = Estados.MovingDOWN
                }
            }
            Estados.Error -> println("Error")
            Estados.MovingUP -> println("El ascensor llegó a Av. G. Barbón")
            Estados.MovingDOWN -> println("El ascensor ya está en movimiento")
        }
    }

    fun nivel_1(estados: Estados) {
        when(estados) {
            Estados.Idle -> {
                if(nivel_actual == 1) {
                    println("Ya estás en Plaza de Compostela")
                }
                else if (nivel_actual == 0) {
                    estado_acual = Estados.MovingUP
                }
            }
            Estados.Error -> println("Error")
            Estados.MovingUP -> println("El ascensor ya está en movimiento")
            Estados.MovingDOWN -> println("El ascensor llegó a Plaza de Compostela")
        }
    }
}