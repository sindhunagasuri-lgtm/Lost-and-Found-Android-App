package com.example.freezeapp.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class FreezeDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "freezeapp.db";
    private static final int DATABASE_VERSION = 2;

    public FreezeDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        final String SQL_CREATE_ACCOUNTS_TABLE =
                "CREATE TABLE " + FreezeContract.AccountEntry.TABLE_NAME + " (" +
                        FreezeContract.AccountEntry.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        FreezeContract.AccountEntry.COLUMN_NAME + " TEXT NOT NULL, " +
                        FreezeContract.AccountEntry.COLUMN_ACCOUNT_NUMBER + " TEXT NOT NULL, " +
                        FreezeContract.AccountEntry.COLUMN_STATUS + " TEXT DEFAULT 'Active');";
        db.execSQL(SQL_CREATE_ACCOUNTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + FreezeContract.AccountEntry.TABLE_NAME);
        onCreate(db);
    }
}
