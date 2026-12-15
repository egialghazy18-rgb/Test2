package com.egiidev.myapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val linearLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            padding = 16
        }
        val editText1 = EditText(this).apply {
            hint = "Masukkan angka pertama"
        }
        val editText2 = EditText(this).apply {
            hint = "Masukkan angka kedua"
        }
        val buttonAdd = Button(this).apply {
            text = "Tambah"
            setOnClickListener {
                val num1 = editText1.text.toString().toDoubleOrNull()
                val num2 = editText2.text.toString().toDoubleOrNull()
                if (num1 != null && num2 != null) {
                    val result = num1 + num2
                    Toast.makeText(this@MainActivity, "Hasil: $result", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@MainActivity, "Masukkan angka yang valid", Toast.LENGTH_SHORT).show()
                }
            }
        }
        val buttonSubtract = Button(this).apply {
            text = "Kurang"
            setOnClickListener {
                val num1 = editText1.text.toString().toDoubleOrNull()
                val num2 = editText2.text.toString().toDoubleOrNull()
                if (num1 != null && num2 != null) {
                    val result = num1 - num2
                    Toast.makeText(this@MainActivity, "Hasil: $result", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@MainActivity, "Masukkan angka yang valid", Toast.LENGTH_SHORT).show()
                }
            }
        }
        val buttonMultiply = Button(this).apply {
            text = "Kali"
            setOnClickListener {
                val num1 = editText1.text.toString().toDoubleOrNull()
                val num2 = editText2.text.toString().toDoubleOrNull()
                if (num1 != null && num2 != null) {
                    val result = num1 * num2
                    Toast.makeText(this@MainActivity, "Hasil: $result", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@MainActivity, "Masukkan angka yang valid", Toast.LENGTH_SHORT).show()
                }
            }
        }
        val buttonDivide = Button(this).apply {
            text = "Bagi"
            setOnClickListener {
                val num1 = editText1.text.toString().toDoubleOrNull()
                val num2 = editText2.text.toString().toDoubleOrNull()
                if (num1 != null && num2 != null && num2 != 0.0) {
                    val result = num1 / num2
                    Toast.makeText(this@MainActivity, "Hasil: $result", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@MainActivity, "Masukkan angka yang valid", Toast.LENGTH_SHORT).show()
                }
            }
        }
        linearLayout.addView(editText1)
        linearLayout.addView(editText2)
        linearLayout.addView(buttonAdd)
        linearLayout.addView(buttonSubtract)
        linearLayout.addView(buttonMultiply)
        linearLayout.addView(buttonDivide)
        setContentView(linearLayout)
    }
}