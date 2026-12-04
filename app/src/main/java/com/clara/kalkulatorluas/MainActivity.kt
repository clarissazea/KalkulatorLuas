package com.clara.kalkulatorluas

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun hitungLuas(view: View) {

        val panjang = findViewById<EditText>(R.id.edtPanjang)
        val lebar = findViewById<EditText>(R.id.edtLebar)
        val hasil = findViewById<TextView>(R.id.txtHasil)

        val inputPanjang = panjang.text.toString()
        val inputLebar = lebar.text.toString()

        if (inputPanjang.isEmpty() || inputLebar.isEmpty()) {
            hasil.text = "Masukkan panjang dan lebar!"
            return
        }

        val p = inputPanjang.toDouble()
        val l = inputLebar.toDouble()

        val luas = p * l

        hasil.text = "Luas: $luas"
    }
}