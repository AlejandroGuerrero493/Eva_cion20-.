package com.example.evaluacinprctica

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SegundaActivity : AppCompatActivity() {
    private lateinit var btnInicio: Button
    private lateinit var btnCuvalles: Button
    private lateinit var txtTitulo: TextView
    private lateinit var txtSubtitulo: TextView
    private lateinit var imgFoto: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        val nombre = intent.getStringExtra("nombre")

        txtTitulo = findViewById(R.id.txtTitulo)
        txtSubtitulo = findViewById(R.id.txtSubtitulo)
        imgFoto = findViewById(R.id.imgFoto)
        btnInicio = findViewById(R.id.btnInicio)
        btnCuvalles = findViewById(R.id.btnCuvalles)

        txtTitulo.text = "Hola, $nombre"
        txtSubtitulo.text = "Bienvenido a tu tarjeta personalizada"
        imgFoto.setImageResource(R.drawable.udg)

        btnInicio.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        btnCuvalles.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.cuvalles.udg.mx"))
            startActivity(intent)
        }
    }
}