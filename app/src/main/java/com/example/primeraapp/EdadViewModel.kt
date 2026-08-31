package com.example.primeraapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class EdadViewModel : ViewModel() {

    private val _resultado = MutableLiveData<String>()
    val resultado: LiveData<String> get() = _resultado

    fun verificarEdad(edadTexto: String) {
        if (edadTexto.isEmpty()) {
            _resultado.value = "Por favor, ingresa tu edad"
            return
        }

        val edad = edadTexto.toIntOrNull()

        if (edad == null || edad < 0) {
            _resultado.value = ""
        } else if (edad >= 18) {
            _resultado.value = "Eres mayor de edad"
        } else {
            _resultado.value = "Eres menor de edad"
        }
    }
}