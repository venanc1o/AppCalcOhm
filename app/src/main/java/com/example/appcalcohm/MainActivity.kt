package com.example.appcalcohm

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var calculaohm: CalculaOhm
    private lateinit var edtNum1: EditText
    private lateinit var edtNum2: EditText
    private lateinit var btnCalcular: Button
    private lateinit var btnLimpar: Button
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inicializa a classe para a lógica de cálculo
        calculaohm = CalculaOhm()

        // Vincula os elementos do layout (XML) às variáveis (Kotlin)
        edtNum1 = findViewById(R.id.edtNum1)
        edtNum2 = findViewById(R.id.edtNum2)
        btnCalcular = findViewById(R.id.btnCalcular)
        btnLimpar = findViewById(R.id.btnLimpar)
        txtResultado = findViewById(R.id.txtResultado)

        // Define a ação para o botão "Calcular Tensão (V)"
        btnCalcular.setOnClickListener {
            try {
                // Converte os textos dos campos para números
                val num1 = edtNum1.text.toString().toDouble()
                val num2 = edtNum2.text.toString().toDouble()

                // Chama o método para calcular a tensão (V = R * I)
                val resultado = calculaohm.calcularPrimeiraLei(num1, num2)

                // Exibe o resultado com a unidade de medida (V)
                txtResultado.text = "Tensão (V): $resultado V"
            } catch (e: NumberFormatException) {
                // Exibe uma mensagem de erro se a entrada não for um número
                txtResultado.text = "Entrada inválida. Digite valores para Resistência e Corrente."
            }
        }

        // Define a ação para o botão "Limpar"
        btnLimpar.setOnClickListener {
            edtNum1.text.clear()
            edtNum2.text.clear()
            txtResultado.text = ""
        }
    }
}