package com.example.primeraapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.Locale

class DivisasViewModel : ViewModel() {

    private val tipoCambio = 3.75

    private val _resultado = MutableLiveData<String>()
    val resultado: LiveData<String> get() = _resultado

    fun convertirDolaresASoles(montoTexto: String) {
        val monto = montoTexto.toDoubleOrNull()
        if (monto == null || monto < 0) {
            _resultado.value = "Ingrese un monto válido"
            return
        }
        val totalSoles = monto * tipoCambio
        _resultado.value = String.format(Locale.US, "S/ %.2f", totalSoles)
    }

    fun convertirSolesADolares(montoTexto: String) {
        val monto = montoTexto.toDoubleOrNull()
        if (monto == null || monto < 0) {
            _resultado.value = "Ingrese un monto válido"
            return
        }
        val totalDolares = monto / tipoCambio
        _resultado.value = String.format(Locale.US, "$ %.2f", totalDolares)
    }
}