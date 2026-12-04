package com.example.mimusica

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ListaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val rvCanciones = findViewById<RecyclerView>(R.id.rvCancionesLista)
        rvCanciones.layoutManager= LinearLayoutManager(this)
    }
    
    override fun onResume() {
        super.onResume()
        cargarCanciones()
    }
    
    fun cargarCanciones() {
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val db = FirebaseFirestore.getInstance()
        db.collection("usuarios").document(uid).collection("canciones")
            .orderBy("titulo")
            .get()
            .addOnCompleteListener(this) {entregado-> 
                if (entregado.isSuccessful)
                {
                    val canciones= mutableListOf<Cancion>()
                    for (documento in entregado.result)
                    {
                        val cancion = Cancion(
                            documento.id,
                            documento.getString("titulo")?:"",
                            documento.getString("artista")?:"",
                            documento.getString("genero")?:"",
                            (documento.getLong("veces")?:0L).toInt()
                        )
                        canciones.add(cancion)
                    }
                    val rvCanciones = findViewById<RecyclerView>(R.id.rvCancionesLista)
                    rvCanciones.adapter= CancionAdapter(canciones)
                }else{
                    Toast.makeText(this, "No se pudo encontrar", Toast.LENGTH_SHORT).show()
                }
            }
    }

    fun btnAgregarOnclick(view: View)
    {
        val intent = Intent(this, BuscarActivity::class.java)
        startActivity(intent)
    }

    fun btnIAOnClick(view: View)
    {
        val intent = Intent(this, IAActivity::class.java)
        startActivity(intent)
    }

    fun btnSalirOnClick(view: View)
    {
        finish()
    }
}