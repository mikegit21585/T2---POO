package com.example.poo.ejerciciospoo
/*
Crea la clase CuentaBancaria con propiedades: titular (String) y saldo (Double, empieza
en 0.0).
• Agrega el método depositar(cantidad: Double) que sume al saldo e imprima el nuevo
saldo.
• Agrega el método retirar(cantidad: Double) que reste del saldo SOLO si hay suficiente
dinero; si no, imprime un mensaje de error.
• Agrega el método mostrarSaldo() que imprima el saldo actual del titular.
• Prueba la cuenta realizando al menos 3 operaciones distintas.
Código de inicio

 */

class CuentaBancaria(val titular: String) {
    var saldo: Double = 0.0
    fun depositar(cantidad: Double) {
        if (cantidad > 0) {
            saldo += cantidad
            println("Depósito exitoso. Nuevo saldo de $titular: $$saldo")
        } else {
            println("Error: La cantidad a depositar debe ser positiva")
        }
    }
    fun retirar(cantidad: Double) {
        if (cantidad <= 0) {
            println("Error: La cantidad a retirar debe ser positiva")
        } else if (cantidad <= saldo) {
            saldo -= cantidad
            println("Retiro exitoso. Nuevo saldo de $titular: $$saldo")
        } else {
            println("Error: Saldo insuficiente. Saldo actual: $$saldo, intentaste retirar: $$cantidad")
        }
    }
    fun mostrarSaldo() {
        println("El saldo actual de $titular es: $$saldo")
    }
}
fun main() {
    val cuenta = CuentaBancaria("María García")
    cuenta.depositar(1000.0)
    cuenta.retirar(400.0)
    cuenta.retirar(800.0) // No debe permitirlo
    cuenta.mostrarSaldo()
}