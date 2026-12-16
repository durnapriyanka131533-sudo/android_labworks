package com.example.contentproviderexample;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;

public class StudentProvider extends ContentProvider {
    private StudentDbHelper dbHelper;
    private static final int STUDENTS = 100;
    private static final int STUDENT_ID = 101;
    private static final UriMatcher URI_MATCHER = new UriMatcher(UriMatcher.NO_MATCH);

    static {
        URI_MATCHER.addURI(StudentContract.AUTHORITY, "students", STUDENTS);
        URI_MATCHER.addURI(StudentContract.AUTHORITY, "students/#", STUDENT_ID);
    }

    @Override public boolean onCreate() {
        dbHelper = new StudentDbHelper(getContext());
        return true;
    }

    @Override public Cursor query(Uri uri, String[] projection, String selection,
                                  String[] selectionArgs, String sortOrder) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor;
        switch (URI_MATCHER.match(uri)) {
            case STUDENTS:
                cursor = db.query(StudentContract.StudentEntry.TABLE_NAME, projection,
                        selection, selectionArgs, null, null, sortOrder);
                break;
            case STUDENT_ID:
                String id = uri.getLastPathSegment();
                cursor = db.query(StudentContract.StudentEntry.TABLE_NAME, projection,
                        StudentContract.StudentEntry._ID + "=?", new String[]{id},
                        null, null, sortOrder);
                break;
            default: throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        if (getContext() != null) cursor.setNotificationUri(
                getContext().getContentResolver(), uri);
        return cursor;
    }

    @Override public Uri insert(Uri uri, ContentValues values) {
        if (URI_MATCHER.match(uri) != STUDENTS)
            throw new IllegalArgumentException("Invalid insert URI: " + uri);
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        long id = db.insert(StudentContract.StudentEntry.TABLE_NAME, null, values);
        if (id == -1) return null;
        Uri newUri = ContentUris.withAppendedId(StudentContract.CONTENT_URI, id);
        if (getContext() != null) getContext().getContentResolver().notifyChange(newUri, null);
        return newUri;
    }

    @Override public int delete(Uri uri, String selection, String[] selectionArgs) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int count;
        switch (URI_MATCHER.match(uri)) {
            case STUDENTS:
                count = db.delete(StudentContract.StudentEntry.TABLE_NAME, selection, selectionArgs);
                break;
            case STUDENT_ID:
                count = db.delete(StudentContract.StudentEntry.TABLE_NAME,
                        StudentContract.StudentEntry._ID + "=?",
                        new String[]{uri.getLastPathSegment()});
                break;
            default: throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        if (count > 0 && getContext() != null)
            getContext().getContentResolver().notifyChange(uri, null);
        return count;
    }

    @Override public int update(Uri uri, ContentValues values, String selection,
                                String[] selectionArgs) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int count;
        switch (URI_MATCHER.match(uri)) {
            case STUDENTS:
                count = db.update(StudentContract.StudentEntry.TABLE_NAME, values,
                        selection, selectionArgs);
                break;
            case STUDENT_ID:
                count = db.update(StudentContract.StudentEntry.TABLE_NAME, values,
                        StudentContract.StudentEntry._ID + "=?",
                        new String[]{uri.getLastPathSegment()});
                break;
            default: throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        if (count > 0 && getContext() != null)
            getContext().getContentResolver().notifyChange(uri, null);
        return count;
    }

    @Override public String getType(Uri uri) {
        switch (URI_MATCHER.match(uri)) {
            case STUDENTS: return StudentContract.StudentEntry.CONTENT_TYPE;
            case STUDENT_ID: return StudentContract.StudentEntry.CONTENT_ITEM_TYPE;
            default: throw new IllegalArgumentException("Unknown URI: " + uri);
        }
    }
}
