package com.pratakalss

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val titulo = TextView(this).apply {
            text = "PrataKalss"
            textSize = 32f
            gravity = Gravity.CENTER
        }

        val descricao = TextView(this).apply {
            text = "Chamadas e tela compartilhada com seus amigos"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 24)
        }

        val botao = Button(this).apply {
            text = "Criar sala"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "A criação de salas será adicionada em seguida.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(titulo)
        layout.addView(descricao)
        layout.addView(botao)

        setContentView(layout)
    }
}
