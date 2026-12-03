package com.example.mimusica

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class NuevaCancionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_nueva_cancion)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun btnGuardarOnClick(view: View)
    {
        //region Variables
        val edtTitulo = findViewById<EditText>(R.id.edtTituloNueva)
        val edtArtista = findViewById<EditText>(R.id.edtArtistaNueva)
        val spnGenero = findViewById<Spinner>(R.id.spnGeneroNueva)
         val titulo = edtTitulo.text.toString().trim()
        val artista = edtArtista.text.toString().trim()
        val genero = spnGenero.selectedItem.toString()
        //endRegion

        if(titulo.isEmpty())
        {
            edtTitulo.error="Escribe el título"
            edtTitulo.requestFocus()
            return
        }
        if(artista.isEmpty())
        {
            edtArtista.error="Escribe el artista"
            edtArtista.requestFocus()
            return
        }

        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val datos = hashMapOf(
            "titulo" to titulo,
            "artista" to artista,
            "genero" to genero,
            "veces" to 0
        )

        val db = FirebaseFirestore.getInstance()
        db.collection("usuarios").document(uid).collection("canciones")
            .add(datos)
            .addOnCompleteListener(this) {entregado->
                if(entregado.isSuccessful)
                {
                    Toast.makeText(this, "Canción guardada", Toast.LENGTH_SHORT).show()
                    finish()
                }else {
                    Toast.makeText(this, "Error: ${entregado.exception?.message}", Toast.LENGTH_SHORT).show()
                }

            }
    }
    fun btnCancelarOnClick(view: View)
    {
        finish()
    }
}