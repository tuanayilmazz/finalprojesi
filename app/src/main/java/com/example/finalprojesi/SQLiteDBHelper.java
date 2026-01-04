package com.example.finalprojesi;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;



public class SQLiteDBHelper extends SQLiteOpenHelper {

    public SQLiteDBHelper(Context ctx){
        super(ctx,"notlar.db",null,2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE Ogrenci(id INTEGER PRIMARY KEY AUTOINCREMENT,ad text ,soyad text,ort REAL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Ogrenci");
        onCreate(db);
    }

    public boolean ekle(String ad, String soyad, double ort){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("ad", ad);
        cv.put("soyad", soyad);
        cv.put("ort", ort);
        return db.insert("Ogrenci", null, cv) != -1;

    }
}


