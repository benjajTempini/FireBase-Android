package com.example.firebase_android

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore



class ToDoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_to_do)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = Firebase.firestore

        val todo = hashMapOf(
            "title" to "Tarea 1",
            "descripcopm" to "hacer la cama",
            "state" to false
        )

        db.collection("todo").add(todo)
            .addOnSuccessListener {
                doc ->
                Log.d("Firebase","Se intento el el documento $doc")
            }
            .addOnFailureListener {
                error ->
                Log.w("Firebase","Hubo un error al insertar el documento $error")
            }

        db.collection("todo").get()
            .addOnSuccessListener {
                data ->
                for (document in data){
                    Log.d("Firebase","$document")
                }
            }
            .addOnFailureListener {
                error ->
                Log.w("Firebase","Hubo un error al leer la coleccion $error")
            }

    }

}