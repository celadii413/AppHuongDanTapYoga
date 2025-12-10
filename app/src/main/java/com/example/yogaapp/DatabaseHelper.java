package com.example.yogaapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;
import com.example.yogaapp.model.ScheduleItem;
import com.example.yogaapp.model.YogaPose;
import com.example.yogaapp.YogaData;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "YogaDB";
    private static final int DB_VERSION = 5;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, fullname TEXT, username TEXT, email TEXT, password TEXT, avatar_path TEXT)");

        db.execSQL("CREATE TABLE schedule (id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER, pose_name TEXT, datetime TEXT, status INTEGER DEFAULT 0)");

        db.execSQL("CREATE TABLE favorites (id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER, pose_name TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS schedule");
        db.execSQL("DROP TABLE IF EXISTS favorites");
        onCreate(db);
    }

    public boolean registerUser(String fullname, String username, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("fullname", fullname);
        values.put("username", username);
        values.put("email", email);
        values.put("password", password);
        long result = db.insert("users", null, values);
        return result != -1;
    }

    public int checkLogin(String userOrEmail, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM users WHERE (username=? OR email=?) AND password=?",
                new String[]{userOrEmail, userOrEmail, password});
        int userId = -1;
        if (cursor.moveToFirst()) {
            userId = cursor.getInt(0);
        }
        cursor.close();
        return userId;
    }

    public String[] getUserDetails(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        // Lấy thêm avatar_path
        Cursor cursor = db.rawQuery("SELECT fullname, username, email, avatar_path FROM users WHERE id=?", new String[]{String.valueOf(userId)});
        String[] details = new String[4];
        if (cursor.moveToFirst()) {
            details[0] = cursor.getString(0);
            details[1] = cursor.getString(1);
            details[2] = cursor.getString(2);
            details[3] = cursor.getString(3);
        }
        cursor.close();
        return details;
    }

    public void updateAvatar(int userId, String path) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("avatar_path", path);
        db.update("users", values, "id=?", new String[]{String.valueOf(userId)});
    }

    public String getUserName(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String name = "";
        Cursor cursor = db.rawQuery("SELECT fullname, username FROM users WHERE id=?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            String fullName = cursor.getString(0);
            String userName = cursor.getString(1);
            if (fullName != null && !fullName.isEmpty()) {
                name = fullName;
            } else {
                name = userName;
            }
        }
        cursor.close();
        return name;
    }

    public void updateFullName(int userId, String newName) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("fullname", newName);
        db.update("users", values, "id=?", new String[]{String.valueOf(userId)});
    }

    public boolean updatePassword(int userId, String oldPass, String newPass) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM users WHERE id=? AND password=?", new String[]{String.valueOf(userId), oldPass});
        if (cursor.getCount() > 0) {
            ContentValues values = new ContentValues();
            values.put("password", newPass);
            db.update("users", values, "id=?", new String[]{String.valueOf(userId)});
            cursor.close();
            return true;
        }
        cursor.close();
        return false;
    }

    public boolean resetPassword(String username, String email, String newPass) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM users WHERE username=? AND email=?", new String[]{username, email});
        if (cursor.getCount() > 0) {
            ContentValues values = new ContentValues();
            values.put("password", newPass);
            db.update("users", values, "username=? AND email=?", new String[]{username, email});
            cursor.close();
            return true;
        }
        cursor.close();
        return false;
    }

    public void addSchedule(int userId, String poseName, String dateTime) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("pose_name", poseName);
        values.put("datetime", dateTime);
        values.put("status", 0);
        db.insert("schedule", null, values);
    }

    public List<ScheduleItem> getAllSchedules(int userId) {
        List<ScheduleItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, pose_name, datetime, status FROM schedule WHERE user_id = ?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String time = cursor.getString(2);
                int status = cursor.getInt(3);
                YogaPose pose = YogaData.getPoseByName(name);
                int imgRes = (pose != null) ? pose.imageRes : R.drawable.ic_launcher_background;
                int vidRes = (pose != null) ? pose.videoRes : 0;
                list.add(new ScheduleItem(id, name, time, imgRes, vidRes, status));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public List<ScheduleItem> getScheduleItems(int userId) {
        return getAllSchedules(userId);
    }

    public void deleteSchedule(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("schedule", "id=?", new String[]{String.valueOf(id)});
    }

    public void updateScheduleStatus(int id, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("status", status);
        db.update("schedule", values, "id=?", new String[]{String.valueOf(id)});
    }

    public void addFavorite(int userId, String poseName) {
        if (!isFavorite(userId, poseName)) {
            SQLiteDatabase db = this.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put("user_id", userId);
            values.put("pose_name", poseName);
            db.insert("favorites", null, values);
        }
    }

    public void removeFavorite(int userId, String poseName) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("favorites", "user_id=? AND pose_name=?", new String[]{String.valueOf(userId), poseName});
    }

    public boolean isFavorite(int userId, String poseName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM favorites WHERE user_id=? AND pose_name=?", new String[]{String.valueOf(userId), poseName});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public List<String> getFavoriteList(int userId) {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT pose_name FROM favorites WHERE user_id=?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            do {
                list.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}