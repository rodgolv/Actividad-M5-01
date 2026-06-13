package com.example.fibonacci

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Declaración de las vistas
    private lateinit var tvFibonacciValue: TextView
    private lateinit var btnForward: Button
    private lateinit var btnBackward: Button

    // Estado actual de la secuencia (representa la n)
    private var currentStep = 0

    // Estructura de datos para la memoization
    // Almacena cálculos previos para evitar recalcular ramas del árbol recursivo.
    private val memo = mutableMapOf<Int, Long>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Vinculación de vistas XML con código
        tvFibonacciValue = findViewById(R.id.tvFibonacciValue)
        btnForward = findViewById(R.id.btnForward)
        btnBackward = findViewById(R.id.btnBackward)

        // Inicializamos los casos base en la memoria
        memo[1] = 1L
        memo[2] = 1L

        // 2. Configuración del botón de avance
        btnForward.setOnClickListener {
            currentStep++
            actualizarVista()
        }

        // 3. Configuración del botón de atrás
        btnBackward.setOnClickListener {
            if (currentStep > 1) { // Asi evitamos que retroceda a un estado inválido
                currentStep--
                actualizarVista()
            }
        }
    }

    private fun actualizarVista() {
        // Calculamos el valor de Fibonacci para la n actual
        val fibValue = calculateFibonacci(currentStep)

        // Mostramos el resultado en el TextView
        tvFibonacciValue.text = fibValue.toString()
    }

    /**
     * Calcula la secuencia de Fibonacci utilizando recursividad y memoization.
     */
    private fun calculateFibonacci(n: Int): Long {
        // Validación de seguridad
        if (n <= 0) return 0L

        // Este es un paso clave de la memoization:
        // Si ya calculamos este valor previamente, lo retornamos desde la memoria
        // en lugar de volver a ejecutar las llamadas recursivas.
        if (memo.containsKey(n)) {
            return memo[n]!!
        }

        // Si no está en memoria, aplicamos la recursividad estándar
        val resultado = calculateFibonacci(n - 1) + calculateFibonacci(n - 2)

        // Guardamos el resultado en nuestro mapa antes de retornarlo
        memo[n] = resultado

        return resultado
    }
}