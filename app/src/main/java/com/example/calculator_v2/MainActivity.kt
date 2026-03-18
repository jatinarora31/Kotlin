package com.example.calculator_v2

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Entity

class MainActivity : AppCompatActivity() {

    lateinit var result: TextView
    var firstNumber = 0
    var operator = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        result = findViewById(R.id.result)

    }

    fun numberClick(view: View) {
        val button = view as Button
        val number = button.text.toString()

        if (result.text == "0")
            result.text = number
        else
            result.append(number)
    }

    fun operatorClick(view: View) {
        val button = view as Button
        val op = button.text.toString()
        result.append(op)
    }

    fun equalClick(view: View) {

        val expr = result.text.toString()
        try {
            val res = evaluateExpression(expr)
            result.text = res.toString()
        } catch (e: Exception) {
            result.text = "ERROR"
        }
    }

    fun clearClick(view: View) {
        result.text = "0"
        firstNumber = 0
        operator = ""
    }

    fun evaluateExpression(expr: String): Int {

        var expression = expr

        while (expression.contains("*")) {
            val regex = Regex("(\\d+)\\*(\\d+)")
            val match = regex.find(expression)
            if (match != null) {
                val a = match.groupValues[1].toInt()
                val b = match.groupValues[2].toInt()
                val res = a * b
                expression = expression.replaceFirst(regex, res.toString())
            }
        }

        while (expression.contains("/")) {
            val regex = Regex("(\\d+)/(\\d+)")
            val match = regex.find(expression)
            if (match != null) {
                val a = match.groupValues[1].toInt()
                val b = match.groupValues[2].toInt()
                val res = a / b
                expression = expression.replaceFirst(regex, res.toString())
            }
        }

        while (expression.contains("+")) {
            val regex = Regex("(\\d+)\\+(\\d+)")
            val match = regex.find(expression)
            if (match != null) {
                val a = match.groupValues[1].toInt()
                val b = match.groupValues[2].toInt()
                val res = a + b
                expression = expression.replaceFirst(regex, res.toString())
            }
        }

        while (expression.contains("-")) {
            val regex = Regex("(\\d+)-(\\d+)")
            val match = regex.find(expression)
            if (match != null) {
                val a = match.groupValues[1].toInt()
                val b = match.groupValues[2].toInt()
                val res = a - b
                expression = expression.replaceFirst(regex, res.toString())
            }
        }

        return expression.toInt()
    }
}