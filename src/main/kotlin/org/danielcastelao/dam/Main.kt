package org.danielcastelao.dam

    fun main() {
        val botonera: Botonera = Botonera()

        botonera.nivel_0(Estados.Idle(0))
        botonera.nivel_1(Estados.Idle(0))

        botonera.nivel_0(Estados.Idle(1))
        botonera.nivel_1(Estados.Idle(1))

        botonera.nivel_0(Estados.Idle(2))
        botonera.nivel_1(Estados.Idle(2))
    }