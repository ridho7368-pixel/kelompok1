package com.example.kelompok1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var tvHasil: TextView? = null
    private var angka: String = ""
    private var operator: String = ""
    private var nilai1: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvHasil = findViewById(R.id.tvHasil)
    }

    fun klikAngka(view: View) {
        val btn = view as Button   // ✅ ambil tombol yang diklik
        angka += btn.text.toString()  // ✅ tambah angka
        tvHasil?.text = angka
    }

    fun klikOperator(view: View) {
        if (angka.isEmpty()) return

        val btn = view as Button
        nilai1 = angka.toDouble() ?: 0.0
        operator = btn.text.toString()
        angka = ""
        tvHasil?.text = operator   // opsional (biar kelihatan operator)
    }

    fun hitung(view: View) {
        if (angka.isEmpty() || operator.isEmpty()) return

        val nilai2 = angka.toDouble() ?: 0.0
        var hasil = 0.0

        when (operator) {
            "+" -> hasil = nilai1 + nilai2
            "-" -> hasil = nilai1 - nilai2
            "×" -> hasil = nilai1 * nilai2
            "÷" -> {
                if (nilai2 == 0.0) {
                    tvHasil?.text = "Error"
                    angka = ""
                    return
                }
                hasil = nilai1 / nilai2
            }
        }

        tvHasil?.text = hasil.toString()
        angka = hasil.toString()
    }

    fun clear(view: View) {
        angka = ""
        operator = ""
        nilai1 = 0.0
        tvHasil?.text = "0"
    }
}