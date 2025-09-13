package com.example.promedios

fun main ()
{
    // crear el objeto

    val cal = AnalizadorCalificaciones()

    //se capturan las calificaciones con un  ciclo for

    println("captura las calificaciones...")
    for(i in 1..7){
        println("captura la calificacion : ${i}")
        val calificacion=readln().toFloat()
        cal.AgregarCalificacion(calificacion)
    }

    //salida de datos

    cal.Imprimir()
    println("PROMEDIO: ")
    cal.CalcularPromedio()

    println("REPROBADAS: ")
    cal.ContarReprobadas()

    println("APROBADAS: ")
    cal.ContarAprobadas()
    println("CALIFICACION MAXIMA: ")
    cal.ObtenerCalfMaxima()
    println("CALIFICACION MINIMA: ")
    cal.ObtenerCalfMinima()



}