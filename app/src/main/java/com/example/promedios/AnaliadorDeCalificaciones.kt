package com.example.promedios

class AnaliadorDeCalificaciones {
    var calificaciones = mutableListOf<Float>()

    fun AgregarCalificacion(calificacion: Float) {
        calificaciones.add(calificacion)
    }


    fun Imprimir() {
        println("las calificaciones capturadas son: ")

        for (i in 1..calificaciones.size) {
            println("la calificacion numero: ${i} es :${calificaciones[i - 1]}")
        }
    }
    fun ContarReprobadas(){
        var reprobadas: Int=0
        for(i in calificaciones){
            if(i<7.0F){
                reprobadas++
            }
        }
        println("el numero de calificaciones reprobadas es : ${reprobadas}")
    }
    fun ContarAprobadas(){
        var aprobadas: Int=0
        for(i in calificaciones){
            if(i>=7.0F){
                aprobadas++
            }
        }
        println("el numero de calificaciones aprobadas es : ${aprobadas}")
    }
    fun CalcularPromedio(){
        var cal=calificaciones.average()
        var calf=String.format("%.2f",cal)
        println("el promedio de las calificaciones es : ${calf}")
    }

    fun ObtenerCalfMaxima(){
        var max=calificaciones.maxOrNull()
        println("la calificacion maxima es : ${max}")

    }
    fun ObtenerCalfMinima(){
        var min=calificaciones.minOrNull()
        println("la calificacion minima es : ${min}")
    }
}