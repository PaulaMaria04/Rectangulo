package com.example.rectangulo.Contract

interface RectanguloContract {

    // Vista
    interface RectanguloView {
        fun ShowArea(area: Float)
        fun ShowPerimetro(perimetro: Float)
        fun ShowTipoRectangulo(tipo: String)
        fun ShowError()
    }

    // Modelo
    interface RectanguloModel {
        fun CalcularArea(base: Float, altura: Float): Float
        fun CalcularPerimetro(base: Float, altura: Float): Float
        fun CalcularTipoRectangulo(base: Float, altura: Float): String
        fun ValidarRectangulo(base: Float, altura: Float): Boolean
    }

    // Presenter
    interface RectanguloPresenter {
        fun CalcularArea(base: Float, altura: Float)
        fun CalcularPerimetro(base: Float, altura: Float)
        fun CalcularTipoRectangulo(base: Float, altura: Float)
    }
}
