package com.example.imepac

import android.content.Intent
import android.os.Bundle
import android.os.CpuUsageInfo
import android.util.Log.e
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth
import android.view.View
import com.google.firebase.firestore.FirebaseFirestore

class FormCadastro : AppCompatActivity() {

    private lateinit var edit_nome: EditText
    private lateinit var edit_email: EditText
    private lateinit var edit_senha: EditText
    private lateinit var edit_idade: EditText
    private lateinit var edit_sexo: EditText
    private lateinit var btnCadastrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_form_cadastro)

        getSupportActionBar()?.hide();

        edit_nome = findViewById(R.id.edit_nome)
        edit_email = findViewById(R.id.edit_email)
        edit_senha = findViewById(R.id.edit_senha)
        edit_idade = findViewById(R.id.edit_idade)
        edit_sexo = findViewById(R.id.edit_sexo)
        btnCadastrar = findViewById(R.id.btn_cadastrar)

        btnCadastrar.setOnClickListener {
            val nome = edit_nome.text.toString().trim()
            val email = edit_email.text.toString().trim()
            val senha = edit_senha.text.toString().trim()
            val idade = edit_idade.text.toString().trim()
            val sexo = edit_sexo.text.toString().trim()

            if( nome.isEmpty() || email.isEmpty() || senha.isEmpty() || idade.isEmpty() || sexo.isEmpty()){
                val mensagemErro = "Campos não preenchidos, tente novamente"
                val snackbar = Snackbar.make(it, mensagemErro, Snackbar.LENGTH_SHORT);
                snackbar.show()
            } else {
                cadastrarUsuario(it);
            }
        }
    }

    fun cadastrarUsuario (it: View){
        val email = edit_email.text.toString().trim()
        val senha = edit_senha.text.toString().trim()
        FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, senha)
            .addOnCompleteListener { task ->
                if (task.isSuccessful){
                    salvarDadosUsuario()
                    val mensagemOk = "Cadastro realizado com sucesso"
                    val snackbar = Snackbar.make(it, mensagemOk, Snackbar.LENGTH_LONG)
                    snackbar.show();
                } else {
                    val mensagemErro = task.exception?.message ?: "Erro desconhecido"
                    val snackbar = Snackbar.make(it, mensagemErro, Snackbar.LENGTH_LONG)
                    snackbar.show()
                }
        }
    }

    fun salvarDadosUsuario(){
        val db = FirebaseFirestore.getInstance()
        val nome = edit_nome.text.toString().trim()
        val usuarioID = FirebaseAuth.getInstance().currentUser?.uid
        val email = FirebaseAuth.getInstance().currentUser?.email
        val sexo = edit_sexo.text.toString().trim()
        val idade = edit_idade.text.toString().trim()
        if (usuarioID != null && email != null){
            val usuarios = hashMapOf(
                "nome" to nome,
                "email" to email,
                "idade" to idade,
                "sexo" to sexo,
                "uid" to usuarioID
            )
            db.collection("Usuarios")
                .add(usuarios)
                .addOnSuccessListener { documentReference -> // add com sucesso
                    println("Documento adicionado com ID: ${documentReference.id}")
                }
                .addOnFailureListener { e -> // ocorreu um erro ao adicionar
                    println("Erro ao adicionar documento: $e")
                }
        } else { // usuario nao esta autenticado
            println("Erro na autenticação")
        }
    }
}

















