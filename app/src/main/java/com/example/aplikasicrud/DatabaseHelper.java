package com.example.aplikasicrud;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "mobiledatabase";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_BUKU = "BUKU";
    private static final String COL_ID = "_id";
    private static final String COL_TITLE = "title";
    private static final String COL_ISBN = "isbn";
    private static final String COL_PUBLISHER = "publisher";

    private static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_BUKU + " (" +
                    COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_TITLE + " TEXT, " +
                    COL_ISBN + " TEXT, " +
                    COL_PUBLISHER + " TEXT);";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BUKU);
        onCreate(db);
    }

    public void insertBook(String title, String isbn, String publisher) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, title);
        values.put(COL_ISBN, isbn);
        values.put(COL_PUBLISHER, publisher);
        db.insert(TABLE_BUKU, null, values);
        db.close();
    }

    public void updateBook(int id, String title, String isbn, String publisher) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, title);
        values.put(COL_ISBN, isbn);
        values.put(COL_PUBLISHER, publisher);
        db.update(TABLE_BUKU, values, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void deleteBook(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BUKU, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public ArrayList<String> getAllBooks() {
        ArrayList<String> books = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BUKU, null);

        if (cursor.moveToFirst()) {
            do {
                String data = cursor.getInt(0) + ". " +
                        cursor.getString(1) + " | " +
                        cursor.getString(2) + " | " +
                        cursor.getString(3);
                books.add(data);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return books;
    }
}
