package com.example.poo.ejerciciospoo

/*
Crea la clase abstracta Vehiculo con propiedades: marca (String) y velocidadMaxima (Int).
• Agrega el método abstracto tipoVehiculo(): String.
• Agrega el método mostrarInfo() que use tipoVehiculo() para imprimir: '[Tipo]: [marca] — Vel. máx: [velocidadMaxima] km/h'
• Crea las clases Auto, Moto y Camion que hereden de Vehiculo e implementen tipoVehiculo().
• En main(), crea una lista con al menos un vehículo de cada tipo y recórrela llamando mostrarInfo() en cada uno.
*/

abstract class Vehiculo(val marca: String, val velocidadMaxima: Int) {
    abstract fun tipoVehiculo(): String

    fun mostrarInfo() {
        println("${tipoVehiculo()}: $marca — Vel. máx: $velocidadMaxima km/h")
    }
}

class Auto(marca: String, velocidadMaxima: Int) : Vehiculo(marca, velocidadMaxima) {
    override fun tipoVehiculo(): String = "Auto"
}

// Clases faltantes: Moto y Camion
class Moto(marca: String, velocidadMaxima: Int) : Vehiculo(marca, velocidadMaxima) {
    override fun tipoVehiculo(): String = "Moto"
}

class Camion(marca: String, velocidadMaxima: Int) : Vehiculo(marca, velocidadMaxima) {
    override fun tipoVehiculo(): String = "Camion"
}

fun main() {
    val vehiculos: List<Vehiculo> = listOf(
        Auto("Toyota", 180),
        Moto("Honda", 220),
        Camion("Volvo", 120)
    )

    // Recorrer la lista y llamar mostrarInfo() en cada vehículo
    for (vehiculo in vehiculos) {
        vehiculo.mostrarInfo()
    }

    // También puedes usar forEach:
    // vehiculos.forEach { it.mostrarInfo() }
}

/*
Salida esperada
Auto: Toyota — Vel. máx: 180 km/h
Moto: Honda — Vel. máx: 220 km/h
Camion: Volvo — Vel. máx: 120 km/h
*/