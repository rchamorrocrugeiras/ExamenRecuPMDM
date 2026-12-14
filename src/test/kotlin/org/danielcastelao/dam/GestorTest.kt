package org.danielcastelao.dam

import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class GestorTest {
    @BeforeTest
    fun setUp() {
        estado_actual = Estados.Idle
        nivel_actual = 0
        nivel_destino = 0
        fallo = false
        nivel_0 = false
        nivel_1 = false
    }

    @Test
    fun `gestor establece el nivel de error cuando el estado es Error`() {
        println("Test 1 Error")
        estado_actual = Estados.Error
        nivel_actual = 5

        assertEquals(-1, gestor())
        assertEquals(-1, nivel_actual)
    }

    @Test
    fun `test Idle-MovingUP por nivel_1`() {
        println("Test 2 Idle-MovingUP por nivel_1")
        estado_actual = Estados.Idle
        nivel_actual = 0
        nivel_1 = true

        gestor()

        assertEquals(Estados.MovingUP, estado_actual)
    }

    @Test
    fun `test Idle-MovingUP por nivel_destino 1`() {
        println("Test 3 Idle-MovingUP por nivel_destino 1")
        estado_actual = Estados.Idle
        nivel_actual = 0
        nivel_destino = 1

        gestor()

        assertEquals(Estados.MovingUP, estado_actual)
    }

    @Test
    fun `test completo MovingUP-Idle en nivel 1`() {
        println("Test 4 completo MovingUP-Idle en nivel 1")
        estado_actual = Estados.MovingUP
        nivel_actual = 0

        val resultado = gestor()

        assertEquals(Estados.Idle, estado_actual)
        assertEquals(1, resultado)
        assertEquals(1, nivel_actual)
    }

    @Test
    fun `gestor establece el nivel cuando el estado es MovingDOWN`() {
        estado_actual = Estados.MovingDOWN
        nivel_actual = 5

        assertEquals(2, gestor())
        assertEquals(2, nivel_actual)
    }

    @Test
    fun `gestor establece el nivel de error cuando el estado es Error`() {
        estado_actual = Estados.Error
        nivel_actual = 5

        assertEquals(-1, gestor())
        assertEquals(-1, nivel_actual)
    }
}
