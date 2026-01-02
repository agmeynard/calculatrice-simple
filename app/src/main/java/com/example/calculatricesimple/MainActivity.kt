package com.example.calculatricesimple

import android.os.Bundle
import android.widget.Button

import android.widget.TextView

import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var currentInput = ""
    private var firstNumber = 0.0
    private var operator = ""
    private var isNewInput = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialisation du TextView
        tvDisplay = findViewById(R.id.tvDisplay)

        // Liste des boutons chiffres
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
            R.id.btn8, R.id.btn9
        )


        // Gestion des clics sur les chiffres
        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener { view ->
                val button = view as Button
                onNumberClick(button.text.toString())
            }
        }
        // Gestion des clics sur les opérateurs
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { onOperatorClick("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { onOperatorClick("/") }

        // Gestion des boutons Égal et Clear
        findViewById<Button>(R.id.btnEqual).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
    }



    // Fonction pour gérer les chiffres
    private fun onNumberClick(number: String) {
        if (isNewInput) {
            currentInput = number
            isNewInput = false
        } else {
            currentInput += number
        }
        tvDisplay.text = currentInput
    }

    // Fonction pour gérer les opérateurs
    private fun onOperatorClick(op: String) {
        firstNumber = currentInput.toDoubleOrNull() ?: 0.0
        operator = op
        isNewInput = true
    }
    private fun calculateResult() {
        val secondNumber = currentInput.toDoubleOrNull() ?: 0.0
        val result = when (operator) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "*" -> firstNumber * secondNumber
            "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else 0.0
            else -> 0.0
        }



        tvDisplay.text = result.toString()
        currentInput = result.toString()
        isNewInput = true
    }

    private fun clear() {
        currentInput = ""
        firstNumber = 0.0
        operator = ""
        tvDisplay.text = "0"
        isNewInput = true
    }
}
