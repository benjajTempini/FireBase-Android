package com.example.firebase_android

import android.R.attr.password
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class MainActivity : AppCompatActivity() {

    private lateinit var inputcorreo: EditText
    private lateinit var inputpassword: EditText
    private lateinit var btnIniciarSesion: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val db = Firebase.firestore

        inputcorreo = findViewById(R.id.inputcorreo)
        inputpassword = findViewById(R.id.inputpassword)
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion)

        btnIniciarSesion.setOnClickListener {
            val correo = inputcorreo.text.toString()
            val contraseña = inputpassword.text.toString()

            db.collection("users").get()
                .addOnSuccessListener {
                        result ->
                    for (document in result){
                        if(document.data.get("password") == contraseña){

                        }
                    }
                }

        }



        val  intent = Intent(this, ToDoActivity::class.java)
        startActivity(intent)
    }
}