package com.example.primeraapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    // Vinculamos cada ViewModel con el ciclo de vida de la actividad
    private val contadorViewModel: ContadorViewModel by viewModels()
    private val edadViewModel: EdadViewModel by viewModels()
    private val dadoViewModel: DadoViewModel by viewModels()
    private val divisasViewModel: DivisasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // =========================================================
        // RETO 1: CONTADOR CON TOPE Y BOTÓN RESET
        // =========================================================
        /*
        // Enlazamos las vistas del layout
        val tvContador: TextView = findViewById(R.id.tvContador)
        val btnSumar: Button = findViewById(R.id.btnSumar)
        val btnRestar: Button = findViewById(R.id.btnRestar)
        val btnReset: Button = findViewById(R.id.btnReset)

        // Observamos el valor del contador para actualizar el texto y color
        contadorViewModel.numero.observe(this) { valorActualizado ->
            tvContador.text = valorActualizado.toString()

            // Cambiamos a rojo si llega al límite (10), de lo contrario sigue en azul
            if (valorActualizado == 10) {
                tvContador.setTextColor(ContextCompat.getColor(this, R.color.danger_red))
            } else {
                tvContador.setTextColor(ContextCompat.getColor(this, R.color.primary_blue))
            }
        }

        // Acciones al pulsar los botones
        btnSumar.setOnClickListener { contadorViewModel.incrementar() }
        btnRestar.setOnClickListener { contadorViewModel.decrementar() }
        btnReset.setOnClickListener { contadorViewModel.reset() }
        */


        // =========================================================
        // RETO 2: VALIDADOR DE EDAD (ACTIVO)
        // =========================================================
        // Enlazamos la caja de texto, el botón y el resultado
        val etEdad: EditText = findViewById(R.id.etEdad)
        val btnVerificar: Button = findViewById(R.id.btnVerificar)
        val tvResultadoEdad: TextView = findViewById(R.id.tvResultadoEdad)

        // Mostramos el mensaje que calcula el ViewModel
        edadViewModel.resultado.observe(this) { mensaje ->
            tvResultadoEdad.text = mensaje
        }

        // Al hacer clic, enviamos lo que el usuario escribió al ViewModel
        btnVerificar.setOnClickListener {
            val edadTexto = etEdad.text.toString().trim()
            edadViewModel.verificarEdad(edadTexto)
        }


        // =========================================================
        // RETO 3: DADO ALEATORIO
        // =========================================================
        /*
        // Enlazamos la imagen, el texto del número y el botón de lanzar
        val ivDado: ImageView = findViewById(R.id.ivDado)
        val tvNumeroDado: TextView = findViewById(R.id.tvNumeroDado)
        val btnLanzar: Button = findViewById(R.id.btnLanzar)

        // Actualizamos la interfaz cada vez que sale un nuevo número
        dadoViewModel.numeroDado.observe(this) { numero ->
            tvNumeroDado.text = numero.toString()

            // Asignamos el icono o imagen correspondiente según el número obtenido
            val recursoImagen = when (numero) {
                1 -> android.R.drawable.presence_online
                2 -> android.R.drawable.presence_away
                3 -> android.R.drawable.presence_busy
                4 -> android.R.drawable.ic_dialog_info
                5 -> android.R.drawable.ic_dialog_alert
                else -> android.R.drawable.ic_dialog_email
            }
            ivDado.setImageResource(recursoImagen)
        }

        // Generamos un nuevo lanzamiento
        btnLanzar.setOnClickListener {
            dadoViewModel.lanzar()
        }
        */


        // =========================================================
        // RETO 4: CONVERTIDOR DE DIVISAS
        // =========================================================
        /*
        // Enlazamos el campo de monto, los botones de conversión y el texto final
        val etMonto: EditText = findViewById(R.id.etMonto)
        val btnDolaresASoles: Button = findViewById(R.id.btnDolaresASoles)
        val btnSolesADolares: Button = findViewById(R.id.btnSolesADolares)
        val tvResultadoDivisa: TextView = findViewById(R.id.tvResultadoDivisa)

        // Mostramos el monto convertido con su formato de moneda
        divisasViewModel.resultado.observe(this) { resultadoFormateado ->
            tvResultadoDivisa.text = resultadoFormateado
        }

        // Convertimos a soles (USD -> PEN)
        btnDolaresASoles.setOnClickListener {
            val monto = etMonto.text.toString().trim()
            divisasViewModel.convertirDolaresASoles(monto)
        }

        // Convertimos a dólares (PEN -> USD)
        btnSolesADolares.setOnClickListener {
            val monto = etMonto.text.toString().trim()
            divisasViewModel.convertirSolesADolares(monto)
        }
        */
    }
}