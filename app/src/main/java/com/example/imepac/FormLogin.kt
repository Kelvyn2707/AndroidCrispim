package com.example.imepac

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import com.google.firebase.Firebase
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth

class FormLogin : AppCompatActivity() {
    private lateinit var edit_email: EditText
    private lateinit var edit_senha: EditText
    private lateinit var bt_entrada: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_login)
        //Comentario
        supportActionBar?.hide();
        IniciarComponentes();
            val linkFormCadastro = findViewById<TextView>(R.id.text_tela_cadastro)

            linkFormCadastro.setOnClickListener {
                val intent = Intent(this, FormCadastro::class.java)
                startActivity(intent)
            }

        bt_entrada.setOnClickListener() {
            val email = edit_email.text.toString()
            val senha = edit_senha.text.toString()
            if (email.isEmpty() || senha.isEmpty()){
                val mensagemErro = "Campos não preenchidos, tente novamente"
                val snackbar = Snackbar.make(it, mensagemErro, Snackbar.LENGTH_LONG)
                snackbar.show()
            } else {
                AutenticarUsuario();
            }
        }

    }

    fun AutenticarUsuario(){
        val email = edit_email.text.toString()
        val senha = edit_senha.text.toString()

        FirebaseAuth.getInstance().signInWithEmailAndPassword(email, senha).addOnCompleteListener() { task ->
            if (task.isSuccessful) {
                //Comentario
                progressBar.visibility = View.GONE
                val user = FirebaseAuth.getInstance().currentUser
                val intent = Intent(this@FormLogin, TelaPerfil::class.java)
                startActivity(intent)
                finish()
            } else {
                //Comentario
                val mensagemErro = task.exception?.message
                Snackbar.make(
                    findViewById(android.R.id.content),
                    "Erro ao autenticar usuário: $mensagemErro",
                    Snackbar.LENGTH_LONG
                ).show()
            }
        }
    }

    fun IniciarComponentes(){
        edit_email = findViewById(R.id.edit_email_login)
        edit_senha = findViewById(R.id.edit_senha_login)
        bt_entrada = findViewById(R.id.bt_entrada)
        progressBar = findViewById(R.id.progressbar)
    }
}















