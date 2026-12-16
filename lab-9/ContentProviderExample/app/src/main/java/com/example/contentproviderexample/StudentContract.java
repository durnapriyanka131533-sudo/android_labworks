package com.example.contentproviderexample;

import android.net.Uri;
import android.provider.BaseColumns;

public final class StudentContract {
    private StudentContract() {}
    public static final String AUTHORITY = "com.example.contentproviderexample.provider";
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/students");

    public static final class StudentEntry implements BaseColumns {
        public static final String TABLE_NAME = "students";
        public static final String COLUMN_NAME = "name";
        public static final String COLUMN_EMAIL = "email";
        public static final String CONTENT_TYPE =
                "vnd.android.cursor.dir/vnd.com.example.student";
        public static final String CONTENT_ITEM_TYPE =
                "vnd.android.cursor.item/vnd.com.example.student";
    }
}
