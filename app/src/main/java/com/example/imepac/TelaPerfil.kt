package com.example.imepac

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class TelaPerfil : AppCompatActivity() {
    private lateinit var edit_email: EditText
    private lateinit var edit_usuario: EditText
    private lateinit var  bt_sair: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tela_perfil)
        //Comentario
        supportActionBar?.hide();
        IniciarComponentes();
        bt_sair.setOnClickListener {
            FirebaseAuth.getInstance().signOut();
            val intent = Intent(this@TelaPerfil, FormLogin::class.java)
            startActivity(intent);
            finish();
        }
    }
    fun IniciarComponentes() {
        edit_email = findViewById(R.id.textEmailUser)
        edit_usuario = findViewById(R.id.textNomeUser)
        bt_sair = findViewById(R.id.btn_sair)
    }

}