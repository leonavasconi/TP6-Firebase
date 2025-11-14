package com.tovom.appfirebase

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.tovom.appfirebase.databinding.ActivityMainBinding
//${task.exception.message}
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = Firebase.auth
        binding.btnLogin.setOnClickListener {
            var email = binding.editEmail.text.toString()
            var senha = binding.editSenha.text.toString()
            auth.signInWithEmailAndPassword(email,senha)
                .addOnCompleteListener { task ->
                        if (task.isSuccessful){
                            Toast.makeText(this,"Login efetuado com sucesso", Toast.LENGTH_SHORT).show()
                        }else{
                            Toast.makeText(this,"Falha no login", Toast.LENGTH_LONG).show()
                        }
                }
        binding.btnCadastro.setOnClickListener {
            val email = binding.editEmail.text.toString()
            val senha = binding.editSenha.text.toString()
                auth.createUserWithEmailAndPassword(email, senha)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "Cadastro realizado com sucesso", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(this, "Falha no cadastro", Toast.LENGTH_SHORT).show()
                        }
                    }
            }
        }
    }
}