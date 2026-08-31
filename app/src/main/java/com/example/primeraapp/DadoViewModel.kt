package com.example.primeraapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DadoViewModel : ViewModel() {

    private val _numeroDado = MutableLiveData(1)
    val numeroDado: LiveData<Int> get() = _numeroDado

    fun lanzar() {
        _numeroDado.value = Random.nextInt(1, 7)
    }
}