package com.example.tl01examen323020014;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class ContactDbHelper extends SQLiteOpenHelper {

    public ContactDbHelper(Context context) {
        super(context, "contactos.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE contactos(id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, telefono TEXT, imagen TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}

    public void addContact(Contact c) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nombre", c.getName());
        v.put("telefono", c.getPhone());
        v.put("imagen", c.getImage());
        db.insert("contactos", null, v);
    }

    public void deleteContact(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("contactos", "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public List<Contact> getContacts() {
        List<Contact> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM contactos", null);

        while (cursor.moveToNext()) {
            list.add(new Contact(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3)
            ));
        }
        cursor.close();
        return list;
    }
}
