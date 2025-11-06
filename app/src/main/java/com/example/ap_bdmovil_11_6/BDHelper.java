package com.example.ap_bdmovil_11_6;

import static org.xmlpull.v1.XmlPullParser.TEXT;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class BDHelper extends SQLiteOpenHelper {
    public BDHelper(@Nullable Context context) {
        super(context,  "Sala.db", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        //tabla Roles
        db.execSQL("CREATE TABLE roels("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT UNIQUE NOT NULL,"+
                "descripcion TEXT)");


            //Tabla Usuario
            db.execSQL("CREATE TABLE usuario("+
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, "+
                    "nombre TEXT, "+
                    "apellido TEXT, "+
                    "correo TEXT UNIQUE,"+
                    "contrasena TEXT,"+
                    "telefono TEXT,"+
                    "fecha_nac,"+
                    "verificado INTEGER DEFAULT 0 ,"+
                    "id_rol INTEGER,"+
                    "FOREIGN KEY(rol) REFERENCES roels(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS roels");
        db.execSQL("DROP TABLE IF EXISTS usuario");
        onCreate(db);
    }
}
