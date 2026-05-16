package com.example.tarea1amroxanmarin

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ==========================================
        // DEBAJO DE ESTA LÍNEA EJECUTAMOS NUESTRA LÓGICA
        // ==========================================

        Log.d("TAREA_INGE", "--- INICIANDO SISTEMA DE GESTIÓN ACADÉMICA ---")
        Log.d("TAREA_INGE", "Institución: ${ConfiguracionGlobal.nombreInstitucion}")
        Log.d("TAREA_INGE", "Nota mínima de aprobación: ${ConfiguracionGlobal.notaMinima}")
        Log.d("TAREA_INGE", "------------------------------------------------")

        // 1. Crear la lista de estudiantes (Uso de val para inmutabilidad)
        val listaEstudiantes = listOf(
            Estudiante(1, "Roxan Marin", 9.5, "Excelente participación en clase"),
            Estudiante(2, "Carlos Pérez", 7.2, null), // Probando el valor nulo
            Estudiante(3, "Ana Gómez", 5.8, "Debe presentar trabajos pendientes"),
            Estudiante(4, "Luis Torres", 8.0, null)  // Probando otro valor nulo
        )

        // 2. Bucle FOR para iterar sobre la lista de estudiantes
        for (estudiante in listaEstudiantes) {

            // Uso de variables mutables (var) para calcular el estado
            var estadoAcademico = categorizarNota(estudiante.calificacion)

            // Seguridad de Nulos (Null Safety) con operador de llamada segura ?. y operador Elvis ?:
            val obsInge = estudiante.observaciones?.uppercase() ?: "Sin observaciones"

            // Imprimir los resultados en la consola Logcat
            Log.d("TAREA_INGE", "ID: ${estudiante.id} | Estudiante: ${estudiante.nombre}")
            Log.d("TAREA_INGE", "Nota: ${estudiante.calificacion} -> Estado: $estadoAcademico")
            Log.d("TAREA_INGE", "Observaciones: $obsInge")
            Log.d("TAREA_INGE", "------------------------------------------------")
        }
    }

    // Funciones: Implementación de función con parámetros por defecto
    // Control de flujo: Uso de WHEN como expresión para categorizar la nota
    fun categorizarNota(nota: Double = 0.0): String {
        return when (nota) {
            in 0.0..6.9 -> "Reprobado"
            in 7.0..8.9 -> "Bueno"
            in 9.0..10.0 -> "Excelente"
            else -> "Nota No Válida"
        }
    }
}

// ==========================================
// ESTRUCTURAS FUERA DE LA CLASE PRINCIPAL
// ==========================================

// Modelo de Datos: Data Class obligatoria (con campo anulable String?)
data class Estudiante(
    val id: Int,
    val nombre: String,
    val calificacion: Double,
    val observaciones: String? // El signo ? permite que sea anulable
)

// Singleton: Uso de OBJECT para configuraciones globales
object ConfiguracionGlobal {
    val nombreInstitucion: String = "Universidad Técnica"
    val notaMinima: Double = 7.0
}