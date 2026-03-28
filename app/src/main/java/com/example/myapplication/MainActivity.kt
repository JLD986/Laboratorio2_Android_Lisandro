package com.example.myapplication // Verifica que este sea tu paquete real

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

// 1. La data class SIEMPRE fuera de las funciones
data class RegistroLisandro(
    val nombre: String,
    val edad: String,
    val departamento: String
)

class MainActivity : AppCompatActivity() {

    // 2. Declaración limpia con lateinit (15% de programa sin errores)
    private lateinit var etNombre: EditText
    private lateinit var etEdad: EditText
    private lateinit var etDepartamento: EditText
    private lateinit var btnAgregar: Button
    private lateinit var tvDetalles: TextView
    private lateinit var lvNombres: ListView

    // Listas sin el signo "?" para evitar el error de "Type mismatch"
    private lateinit var listaNombres: ArrayList<String>
    private lateinit var listaRegistros: ArrayList<RegistroLisandro>
    private lateinit var adaptador: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 3. Vincular con el XML (15% Diseño)
        etNombre = findViewById(R.id.etNombre)
        etEdad = findViewById(R.id.etEdad)
        etDepartamento = findViewById(R.id.etDepartamento)
        btnAgregar = findViewById(R.id.btnAgregar)
        tvDetalles = findViewById(R.id.tvDetalles)
        lvNombres = findViewById(R.id.lvNombres)

        // 4. Inicializar listas y adaptador
        listaNombres = ArrayList()
        listaRegistros = ArrayList()

        // Usamos android.R para el diseño por defecto de la lista
        adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaNombres)
        lvNombres.adapter = adaptador

        // 5. Lógica para agregar datos (60% Lógica)
        btnAgregar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val edad = etEdad.text.toString().trim()
            val depto = etDepartamento.text.toString().trim()

            if (nombre.isNotEmpty() && edad.isNotEmpty() && depto.isNotEmpty()) {
                // Guardar el registro completo
                listaRegistros.add(RegistroLisandro(nombre, edad, depto))

                // Agregar solo el nombre a la lista visible
                listaNombres.add(nombre)
                adaptador.notifyDataSetChanged()

                // Limpiar campos
                etNombre.text.clear()
                etEdad.text.clear()
                etDepartamento.text.clear()

                Toast.makeText(this, "Datos guardados", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Lisandro, por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        // 6. Mostrar detalles al pulsar un elemento de la lista
        lvNombres.setOnItemClickListener { _, _, position, _ ->
            val seleccionado = listaRegistros[position]
            tvDetalles.text = "Detalles de: ${seleccionado.nombre}\n" +
                    "Edad: ${seleccionado.edad} años\n" +
                    "Departamento: ${seleccionado.departamento}"
        }
    }
}