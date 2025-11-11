package com.example.listado;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button btnGuardar;
    DBHelper db;
    ListView lvRoles;
    ArrayAdapter<Rol> adapter;
    ArrayList<Rol> listaRoles;
    EditText etNombre, etDescripcion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnGuardar = findViewById(R.id.btnGuardar);
        lvRoles = findViewById(R.id.lvRoles);
        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);

        db = new DBHelper(this);

        cargarRoles();


        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString();
            String descripcion = etDescripcion.getText().toString();

            if(nombre.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(MainActivity.this, "Ingrese todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            DBHelper dbHelper = new DBHelper(MainActivity.this);
            boolean insertado = dbHelper.insertarRol(nombre, descripcion);

            if (insertado) {
                etNombre.setText("");
                etDescripcion.setText("");
                // Actualizar la lista de roles
                cargarRoles();
            } else {
                Toast.makeText(MainActivity.this, "Error al guardar el rol", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaRoles);
        lvRoles.setAdapter(adapter);
    }

}