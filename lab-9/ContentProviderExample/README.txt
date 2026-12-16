ANDROID CONTENT PROVIDER DEMO (JAVA)

Project: ContentProviderExample
Package: com.example.contentproviderexample

FEATURES
1. Inserts student name and email through ContentResolver.
2. Displays records by querying the custom ContentProvider.
3. Deletes all student records through ContentResolver.
4. Stores data persistently in SQLite using SQLiteOpenHelper.
5. Implements insert(), query(), update(), delete(), and getType() in StudentProvider.

HOW TO OPEN
1. Extract ContentProviderExample.zip.
2. Open Android Studio.
3. Select File > Open and choose the extracted ContentProviderExample folder.
4. Wait for Gradle sync to finish.
5. Create/start an Android emulator or connect an Android phone with USB debugging enabled.
6. Click Run.

HOW TO DEMONSTRATE
1. Enter a student name and email, then tap INSERT STUDENT.
2. Tap VIEW ALL STUDENTS to see saved records.
3. Close and reopen the app; records remain saved.
4. Tap DELETE ALL STUDENTS to demonstrate delete operation.

CONTENT URI
content://com.example.contentproviderexample.provider/students

NOTE
This is a complete Android Studio source project. Android Studio may download Gradle/Android
build components during the first sync. The ZIP does not include a prebuilt APK.
