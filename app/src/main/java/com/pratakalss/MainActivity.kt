package com.pratakalss

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import kotlin.random.Random

class MainActivity : Activity() {

    private val azul = 0xFF3157D5.toInt()
    private val fundo = 0xFFF5F6FA.toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(fundo)
        }

        val titulo = TextView(this).apply {
            text = "PrataKalss"
            textSize = 32f
            gravity = Gravity.CENTER
        }

        val descricao = TextView(this).apply {
            text = "Crie uma sala ou entre com um código."
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }

        val criar = Button(this).apply {
            text = "Criar sala"
            setBackgroundColor(azul)
            setTextColor(0xFFFFFFFF.toInt())
            setOnClickListener { criarSala() }
        }

        val entrar = Button(this).apply {
            text = "Entrar em sala"
            setOnClickListener { mostrarEntradaDeCodigo() }
        }

        layout.addView(titulo, larguraCheia())
        layout.addView(descricao, larguraCheia())
        layout.addView(criar, larguraCheia())
        layout.addView(entrar, larguraCheia())

        setContentView(layout)
    }

    private fun larguraCheia(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = 12
        }
    }

    private fun criarSala() {
        val codigo = Random.nextInt(100000, 1000000).toString()
        AlertDialog.Builder(this)
            .setTitle("Sala criada")
            .setMessage("Código da sala: $codigo\n\nCompartilhe esse código com seus amigos.")
            .setPositiveButton("OK", null)
            .show()
    }

    private fun mostrarEntradaDeCodigo() {
        val campo = EditText(this).apply {
            hint = "Digite o código da sala"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
        }

        AlertDialog.Builder(this)
            .setTitle("Entrar em sala")
            .setView(campo)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Continuar") { _, _ ->
                val codigo = campo.text.toString().trim()
                if (codigo.length == 6) {
                    Toast.makeText(
                        this,
                        "Código informado: $codigo. A conexão será adicionada na próxima etapa.",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    Toast.makeText(this, "Digite um código de 6 números.", Toast.LENGTH_SHORT).show()
                }
            }
            .show()
    }
}
