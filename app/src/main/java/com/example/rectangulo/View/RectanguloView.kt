package com.example.rectangulo.View

import com.example.rectangulo.Contract.RectanguloContract

class RectanguloView: RectanguloContract.RectanguloView {

    private lateinit var presenter: RectanguloContract.RectanguloPresenter

    fun setPresenter(presentador: RectanguloContract.RectanguloPresenter){
        presenter = presentador
    }

    fun inicio(){
        println("--- Calculadora de Rectángulos ---")
        println("Captura la base...")
        val base = readln().toFloat()
        println("Captura la altura...")
        val altura = readln().toFloat()

        println("... Menú de opciones ...")
        println("[1] Calcular Área")
        println("[2] Calcular Perímetro")
        println("[3] Calcular tipo de Rectángulo")
        println("[4] Salir")
        val op: String = readln()

        when(op){
            "1" -> presenter.CalcularArea(base, altura)
            "2" -> presenter.CalcularPerimetro(base, altura)
            "3" -> presenter.CalcularTipoRectangulo(base, altura)
            "4" -> return
        }
    }

    override fun ShowArea(area: Float) {
        println("El Área del Rectángulo es: ${area} m2")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El Perímetro del Rectángulo es: ${perimetro} m")
    }

    override fun ShowTipoRectangulo(tipo: String) {
        println("El tipo de Rectángulo es: $tipo")
    }

    override fun ShowError() {
        println("Error: los valores capturados no forman un rectángulo válido...")
    }
}
