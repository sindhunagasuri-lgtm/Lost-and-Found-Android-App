package com.example.freezeapp.data;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.Log;

public class FreezeProvider extends ContentProvider {

    private static final String TAG = "FreezeProvider";
    private FreezeDbHelper dbHelper;

    private static final int ACCOUNTS = 100;
    private static final int ACCOUNT_ID = 101;

    private static final UriMatcher uriMatcher = new UriMatcher(UriMatcher.NO_MATCH);

    static {
        uriMatcher.addURI(FreezeContract.CONTENT_AUTHORITY, FreezeContract.PATH_ACCOUNTS, ACCOUNTS);
        uriMatcher.addURI(FreezeContract.CONTENT_AUTHORITY, FreezeContract.PATH_ACCOUNTS + "/#", ACCOUNT_ID);
    }

    @Override
    public boolean onCreate() {
        dbHelper = new FreezeDbHelper(getContext());
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor;

        switch (uriMatcher.match(uri)) {
            case ACCOUNTS:
                cursor = db.query(FreezeContract.AccountEntry.TABLE_NAME, projection, selection,
                        selectionArgs, null, null, sortOrder);
                break;
            case ACCOUNT_ID:
                selection = FreezeContract.AccountEntry.COLUMN_ID + "=?";
                selectionArgs = new String[]{String.valueOf(ContentUris.parseId(uri))};
                cursor = db.query(FreezeContract.AccountEntry.TABLE_NAME, projection, selection,
                        selectionArgs, null, null, sortOrder);
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        return cursor;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        long id = db.insert(FreezeContract.AccountEntry.TABLE_NAME, null, values);
        if (id == -1) {
            Log.e(TAG, "Failed to insert row for " + uri);
            return null;
        }
        return ContentUris.withAppendedId(uri, id);
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        switch (uriMatcher.match(uri)) {
            case ACCOUNT_ID:
                selection = FreezeContract.AccountEntry.COLUMN_ID + "=?";
                selectionArgs = new String[]{String.valueOf(ContentUris.parseId(uri))};
                return db.update(FreezeContract.AccountEntry.TABLE_NAME, values, selection, selectionArgs);
            default:
                return db.update(FreezeContract.AccountEntry.TABLE_NAME, values, selection, selectionArgs);
        }
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        switch (uriMatcher.match(uri)) {
            case ACCOUNT_ID:
                selection = FreezeContract.AccountEntry.COLUMN_ID + "=?";
                selectionArgs = new String[]{String.valueOf(ContentUris.parseId(uri))};
                return db.delete(FreezeContract.AccountEntry.TABLE_NAME, selection, selectionArgs);
            default:
                return db.delete(FreezeContract.AccountEntry.TABLE_NAME, selection, selectionArgs);
        }
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }
}
