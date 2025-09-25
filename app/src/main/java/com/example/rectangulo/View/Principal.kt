package com.example.rectangulo.View

import com.example.rectangulo.Presenter.RectanguloPresenter
import com.example.rectangulo.View.RectanguloView

fun main(){
    var vista= RectanguloView()
    var presentador= RectanguloPresenter(vista)
    vista.setPresenter(presentador)
    println("Punto de entrada...")
    vista.inicio()
}