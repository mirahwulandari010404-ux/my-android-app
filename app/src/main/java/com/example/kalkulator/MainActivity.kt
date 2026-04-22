package com.example.kalkulator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private lateinit var tvPrevious: TextView

    private var currentInput = ""
    private var operator = ""
    private var firstNumber = ""
    private var isNewInput = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvResult = findViewById(R.id.tvResult)
        tvPrevious = findViewById(R.id.tvPreviousCalculation)

        // Number buttons
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                onNumberClick((it as Button).text.toString())
            }
        }

        findViewById<Button>(R.id.btnDecimal).setOnClickListener { onDecimalClick() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { onClear() }
        findViewById<Button>(R.id.btnPlusMinus).setOnClickListener { onPlusMinus() }
        findViewById<Button>(R.id.btnPercent).setOnClickListener { onPercent() }

        // Operators
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperator("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { onOperator("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperator("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperator("÷") }

        // Equals
        findViewById<Button>(R.id.btnEquals).setOnClickListener { onEquals() }
    }

    private fun onNumberClick(num: String) {
        if (isNewInput) {
            currentInput = ""
            isNewInput = false
        }
        currentInput += num
        tvResult.text = currentInput
    }

    private fun onDecimalClick() {
        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) currentInput = "0"
            currentInput += "."
            tvResult.text = currentInput
        }
    }

    private fun onClear() {
        currentInput = ""
        operator = ""
        firstNumber = ""
        tvPrevious.text = ""
        tvResult.text = "0"
    }

    private fun onPlusMinus() {
        if (currentInput.isNotEmpty()) {
            currentInput = if (currentInput.startsWith("-")) {
                currentInput.substring(1)
            } else {
                "-$currentInput"
            }
            tvResult.text = currentInput
        }
    }

    private fun onPercent() {
        if (currentInput.isNotEmpty()) {
            val value = currentInput.toDouble() / 100
            currentInput = value.toString()
            tvResult.text = currentInput
        }
    }

    private fun onOperator(op: String) {
        if (currentInput.isNotEmpty()) {
            firstNumber = currentInput
            operator = op
            tvPrevious.text = "$firstNumber $operator"
            isNewInput = true
        }
    }

    private fun onEquals() {
        if (firstNumber.isEmpty() || currentInput.isEmpty()) return

        val num1 = firstNumber.toDouble()
        val num2 = currentInput.toDouble()
        var result = 0.0

        when (operator) {
            "+" -> result = num1 + num2
            "-" -> result = num1 - num2
            "×" -> result = num1 * num2
            "÷" -> {
                if (num2 != 0.0) result = num1 / num2
                else {
                    tvResult.text = "Error"
                    return
                }
            }
        }

        tvPrevious.text = "$firstNumber $operator $currentInput"
        tvResult.text = if (result % 1 == 0.0) result.toInt().toString() else result.toString()

        currentInput = result.toString()
        isNewInput = true
    }
}