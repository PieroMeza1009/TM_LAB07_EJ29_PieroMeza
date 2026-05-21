package com.PieroMeza.archivointerno

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.PieroMeza.archivointerno.databinding.ActivityMainBinding
import java.io.File

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        private const val FILE_NAME = "textfile_externo.txt"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            guardarArchivo()
        }

        binding.btnLoad.setOnClickListener {
            cargarArchivo()
        }
    }

    private fun guardarArchivo() {
        val texto = binding.editText.text.toString()

        try {
            val directorioExterno = getExternalFilesDir(null)
            val file = File(directorioExterno, FILE_NAME)

            file.writeText(texto)

            Toast.makeText(
                this,
                "Archivo guardado en almacenamiento externo",
                Toast.LENGTH_SHORT
            ).show()

            binding.editText.setText("")

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Error: ${e.message}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun cargarArchivo() {
        try {
            val directorioExterno = getExternalFilesDir(null)
            val file = File(directorioExterno, FILE_NAME)

            if (file.exists()) {
                val contenido = file.readText()
                binding.editText.setText(contenido)

                Toast.makeText(
                    this,
                    "Archivo cargado correctamente desde almacenamiento externo",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "El archivo externo aún no existe",
                    Toast.LENGTH_SHORT
                ).show()
            }

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Error: ${e.message}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}