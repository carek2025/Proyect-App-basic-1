package com.example.proyect;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private EditText editTextNombre, editTextApellido, editTextEmail, editTextContrasena;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        dbHelper = new DatabaseHelper(this);
        editTextNombre = findViewById(R.id.name);
        editTextApellido = findViewById(R.id.lastname);
        editTextEmail = findViewById(R.id.email);
        editTextContrasena = findViewById(R.id.password);

        Button buttonRegistrar = findViewById(R.id.createusers);
        Button buttonVerRegistros = findViewById(R.id.pagelistusers);
        Button buttonPageCreateUsers = findViewById(R.id.pagecreateusers);
        ImageButton imageButton = findViewById(R.id.imageButton2);

        buttonRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = editTextNombre.getText().toString().trim();
                String apellido = editTextApellido.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();
                String contrasena = editTextContrasena.getText().toString().trim();

                if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty() || contrasena.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
                } else {
                    dbHelper.insertarUsuario(nombre, apellido, email, contrasena);
                    Toast.makeText(MainActivity.this, "Usuario registrado", Toast.LENGTH_SHORT).show();
                    editTextNombre.setText("");
                    editTextApellido.setText("");
                    editTextEmail.setText("");
                    editTextContrasena.setText("");
                }
            }
        });

        buttonVerRegistros.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ListUsersActivity.class));
            }
        });

        buttonPageCreateUsers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ya estamos en MainActivity, no hacemos nada
                Toast.makeText(MainActivity.this, "Ya estás en Registrar", Toast.LENGTH_SHORT).show();
            }
        });

        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, Welcome.class));
                finish(); // Finaliza MainActivity para no apilarla
            }
        });
    }
}