package com.example.logicadecision

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity(){
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etPass = findViewById <EditText> (R.id.etPassword)
        val btn = findViewById <Button> (R.id.btnEntrar)
        val tvRes = findViewById <TextView> (R.id.tvResultado)

        //El Receptor
        viewModel.resultado.observe(this){ mensaje ->
            tvRes.text = mensaje
        }

        //El Emisor
        btn.setOnClickListener {
            viewModel.validarClave(etPass.text.toString())
        }
    }
}