package com.example.poo.ejerciciospoo

/*
Define la interfaz Figura con dos métodos: calcularArea(): Double y calcularPerimetro():
Double.
• Crea la clase Rectangulo (base: Double, altura: Double) que implemente Figura.
• Crea la clase Circulo (radio: Double) que implemente Figura. Usa Math.PI para el valor
de pi.
• En main(), crea un rectángulo y un círculo, e imprime su área y perímetro con 2
decimales.
Código de inicio

 */


interface Figura {
    fun calcularArea(): Double
    fun calcularPerimetro(): Double
}
class Rectangulo(val base: Double, val altura: Double) : Figura {
    override fun calcularArea(): Double {
        return base * altura
    }
    override fun calcularPerimetro(): Double {
        return 2 * (base + altura)
    }
}
class Circulo(val radio: Double) : Figura {
    override fun calcularArea(): Double {
        return Math.PI * radio * radio
    }
    override fun calcularPerimetro(): Double {
        return 2 * Math.PI * radio
    }
}

fun main() {
    val rect = Rectangulo(5.0, 3.0)
    val circ = Circulo(4.0)
    println("Rectángulo - Área: $%.2f, Perímetro: $%.2f".format(rect.calcularArea(), rect.calcularPerimetro()))
    println("Círculo - Área: $%.2f, Perímetro: $%.2f".format(circ.calcularArea(), circ.calcularPerimetro()))
}
