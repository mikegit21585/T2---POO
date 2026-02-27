package com.example.poo.ejerciciospoo

/* Crea una clase llamada Persona con las propiedades: nombre (String), edad (Int) y ciudad (String).
• Agrega un método saludar() que imprima: 'Hola, me llamo [nombre] y tengo [edad] años.'
• Agrega un método esMayorDeEdad() que regrese true si la edad es mayor o igual a 18.
• En la función main(), crea dos personas distintas y llama sus métodos.
*/

class Persona(val nombre: String, val edad: Int, val ciudad: String) {
    fun saludar() {
        println("Hola, me llamo $nombre y tengo $edad años.")
    }

    fun esMayorDeEdad(): Boolean {
        return edad >= 18
    }
}

fun main() {
    val persona1 = Persona(nombre = "Ana", edad = 20, ciudad = "Guadalajara")
    val persona2 = Persona(nombre = "Luis", edad = 15, ciudad = "León")

    persona1.saludar()
    println("${persona1.nombre} es mayor de edad: ${persona1.esMayorDeEdad()}")

    persona2.saludar()
    println("${persona2.nombre} es mayor de edad: ${persona2.esMayorDeEdad()}")
}