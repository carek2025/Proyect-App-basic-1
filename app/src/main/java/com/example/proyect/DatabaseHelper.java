package com.example.proyect;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "usuarios.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "usuarios";
    private static final String COL_ID = "id";
    private static final String COL_NOMBRE = "nombre";
    private static final String COL_APELLIDO = "apellido";
    private static final String COL_EMAIL = "email";
    private static final String COL_CONTRASENA = "contrasena";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOMBRE + " TEXT, " +
                COL_APELLIDO + " TEXT, " +
                COL_EMAIL + " TEXT, " +
                COL_CONTRASENA + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void insertarUsuario(String nombre, String apellido, String email, String contrasena) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOMBRE, nombre);
        values.put(COL_APELLIDO, apellido);
        values.put(COL_EMAIL, email);
        values.put(COL_CONTRASENA, contrasena);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
            String nombre = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOMBRE));
            String apellido = cursor.getString(cursor.getColumnIndexOrThrow(COL_APELLIDO));
            String email = cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL));
            String contrasena = cursor.getString(cursor.getColumnIndexOrThrow(COL_CONTRASENA));
            usuarios.add(new Usuario(id, nombre, apellido, email, contrasena));
        }
        cursor.close();
        db.close();
        return usuarios;
    }

    public void actualizarUsuario(int id, String nombre, String apellido, String email, String contrasena) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOMBRE, nombre);
        values.put(COL_APELLIDO, apellido);
        values.put(COL_EMAIL, email);
        values.put(COL_CONTRASENA, contrasena);
        db.update(TABLE_NAME, values, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void eliminarUsuario(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }
}