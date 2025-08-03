package com.example.proyect;
import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {
    private List<Usuario> usuarios;
    private DatabaseHelper dbHelper;
    private Context context;

    public UsuarioAdapter(Context context, List<Usuario> usuarios, DatabaseHelper dbHelper) {
        this.context = context;
        this.usuarios = usuarios;
        this.dbHelper = dbHelper;
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_usuario, parent, false);
        return new UsuarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        Usuario usuario = usuarios.get(position);
        holder.textViewNombre.setText(usuario.getNombre());
        holder.textViewApellido.setText(usuario.getApellido());
        holder.textViewEmail.setText(usuario.getEmail());

        holder.buttonEditar.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_edit_usuario, null);
            builder.setView(dialogView);

            EditText editTextNombre = dialogView.findViewById(R.id.editTextNombre);
            EditText editTextApellido = dialogView.findViewById(R.id.editTextApellido);
            EditText editTextEmail = dialogView.findViewById(R.id.editTextEmail);
            EditText editTextContrasena = dialogView.findViewById(R.id.editTextContrasena);

            editTextNombre.setText(usuario.getNombre());
            editTextApellido.setText(usuario.getApellido());
            editTextEmail.setText(usuario.getEmail());
            editTextContrasena.setText(usuario.getContrasena());

            builder.setPositiveButton("Guardar", (dialog, which) -> {
                String nombre = editTextNombre.getText().toString().trim();
                String apellido = editTextApellido.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();
                String contrasena = editTextContrasena.getText().toString().trim();

                if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty() || contrasena.isEmpty()) {
                    Toast.makeText(context, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                } else {
                    dbHelper.actualizarUsuario(usuario.getId(), nombre, apellido, email, contrasena);
                    usuarios.set(position, new Usuario(usuario.getId(), nombre, apellido, email, contrasena));
                    notifyItemChanged(position);
                    Toast.makeText(context, "Usuario actualizado", Toast.LENGTH_SHORT).show();
                }
            });
            builder.setNegativeButton("Cancelar", null);
            builder.show();
        });

        holder.buttonEliminar.setOnClickListener(v -> {
            dbHelper.eliminarUsuario(usuario.getId());
            usuarios.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, usuarios.size());
            Toast.makeText(context, "Usuario eliminado", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return usuarios.size();
    }

    static class UsuarioViewHolder extends RecyclerView.ViewHolder {
        TextView textViewNombre, textViewApellido, textViewEmail;
        Button buttonEditar, buttonEliminar;

        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewApellido = itemView.findViewById(R.id.textViewApellido);
            textViewEmail = itemView.findViewById(R.id.textViewEmail);
            buttonEditar = itemView.findViewById(R.id.buttonEditar);
            buttonEliminar = itemView.findViewById(R.id.buttonEliminar);
        }
    }
}