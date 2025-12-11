package com.example.yogaapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import com.example.yogaapp.model.ScheduleItem;
import com.example.yogaapp.model.YogaPose;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "yoga.db";
    private static final int DB_VERSION = 1;
    private final Context context;
    private String DB_PATH = "";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        this.context = context;
        DB_PATH = context.getApplicationInfo().dataDir + "/databases/";
        checkAndCopyDatabase();
    }

    private void checkAndCopyDatabase() {
        File dbFile = new File(DB_PATH + DB_NAME);
        if (!dbFile.exists()) {
            this.getReadableDatabase();
            this.close();
            try {
                copyDatabase();
                Log.d("DatabaseHelper", "Đã copy database thành công");
            } catch (IOException e) {
                throw new RuntimeException("Lỗi khi copy database", e);
            }
        }
    }

    private void copyDatabase() throws IOException {
        InputStream mInput = context.getAssets().open(DB_NAME);
        String outFileName = DB_PATH + DB_NAME;
        OutputStream mOutput = new FileOutputStream(outFileName);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = mInput.read(buffer)) > 0) {
            mOutput.write(buffer, 0, length);
        }
        mOutput.flush();
        mOutput.close();
        mInput.close();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (newVersion > oldVersion) {
            File file = new File(DB_PATH + DB_NAME);
            if(file.exists()) file.delete();
            try {
                copyDatabase();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private int getResId(String resName, String defType) {
        return context.getResources().getIdentifier(resName, defType, context.getPackageName());
    }

    public List<YogaPose> getAllPoses() {
        List<YogaPose> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT name, description, instructions, image_name, video_name FROM yoga_poses", null);

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(0);
                String desc = cursor.getString(1);
                String instr = cursor.getString(2);
                String imgName = cursor.getString(3);
                String vidName = cursor.getString(4);

                int imgRes = getResId(imgName, "drawable");
                int vidRes = getResId(vidName, "raw");

                if (imgRes == 0) imgRes = R.drawable.ic_launcher_background;

                list.add(new YogaPose(name, desc, instr, imgRes, vidRes));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public YogaPose getPoseByName(String queryName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT name, description, instructions, image_name, video_name FROM yoga_poses WHERE name = ?", new String[]{queryName});

        YogaPose pose = null;
        if (cursor.moveToFirst()) {
            String name = cursor.getString(0);
            String desc = cursor.getString(1);
            String instr = cursor.getString(2);
            String imgName = cursor.getString(3);
            String vidName = cursor.getString(4);

            int imgRes = getResId(imgName, "drawable");
            int vidRes = getResId(vidName, "raw");
            if (imgRes == 0) imgRes = R.drawable.ic_launcher_background;

            pose = new YogaPose(name, desc, instr, imgRes, vidRes);
        } else {
            cursor.close();
            cursor = db.rawQuery("SELECT name, description, instructions, image_name, video_name FROM yoga_poses WHERE name LIKE ?", new String[]{"%" + queryName + "%"});
            if (cursor.moveToFirst()) {
                String name = cursor.getString(0);
                String desc = cursor.getString(1);
                String instr = cursor.getString(2);
                String imgName = cursor.getString(3);
                String vidName = cursor.getString(4);
                int imgRes = getResId(imgName, "drawable");
                int vidRes = getResId(vidName, "raw");
                if (imgRes == 0) imgRes = R.drawable.ic_launcher_background;
                pose = new YogaPose(name, desc, instr, imgRes, vidRes);
            }
        }
        cursor.close();
        return pose;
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

                YogaPose pose = getPoseByName(name);

                int imgRes = (pose != null) ? pose.imageRes : R.drawable.ic_launcher_background;
                int vidRes = (pose != null) ? pose.videoRes : 0;
                list.add(new ScheduleItem(id, name, time, imgRes, vidRes, status));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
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