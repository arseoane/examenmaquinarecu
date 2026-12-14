package org.danielcastelao.dam

    fun main() {
        val estados: Estados = Estados.Idle(0)
        val botonera: Botonera = Botonera()

        botonera.nivel_0(estados)
        botonera.nivel_1(estados)
    }