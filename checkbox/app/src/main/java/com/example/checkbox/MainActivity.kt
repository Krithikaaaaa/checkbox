package com.example.checkbox

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var pizza: CheckBox
    lateinit var burger: CheckBox
    lateinit var coffee: CheckBox
    lateinit var calculate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pizza = findViewById(R.id.checkPizza)
        burger = findViewById(R.id.checkBurger)
        coffee = findViewById(R.id.checkCoffee)
        calculate = findViewById(R.id.btnCalculate)

        calculate.setOnClickListener {

            var totalAmount = 0

            if (pizza.isChecked) {
                totalAmount += 150
            }

            if (burger.isChecked) {
                totalAmount += 120
            }

            if (coffee.isChecked) {
                totalAmount += 80
            }

            Toast.makeText(
                this,
                "Total Bill = ₹$totalAmount",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}