package com.example.proyect;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ListUsersActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private RecyclerView recyclerViewUsuarios;
    private UsuarioAdapter adapter;
    private List<Usuario> usuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_users);

        dbHelper = new DatabaseHelper(this);
        recyclerViewUsuarios = findViewById(R.id.recyclerViewUsuarios);
        Button buttonPageListUsers = findViewById(R.id.pageListUsers);
        Button buttonPageCreateUsers = findViewById(R.id.pageCreateUsers);
        ImageButton imageButtonBack = findViewById(R.id.imageButtonBack);

        recyclerViewUsuarios.setLayoutManager(new LinearLayoutManager(this));
        usuarios = dbHelper.listarUsuarios();
        adapter = new UsuarioAdapter(this, usuarios, dbHelper);
        recyclerViewUsuarios.setAdapter(adapter);

        buttonPageListUsers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ListUsersActivity.this, "Ya estás en Ver Registros", Toast.LENGTH_SHORT).show();
            }
        });

        buttonPageCreateUsers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ListUsersActivity.this, MainActivity.class));
            }
        });

        imageButtonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ListUsersActivity.this, Welcome.class));
                finish();
            }
        });
    }
}