package com.example.myapplication;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;

import androidx.core.app.ActivityCompat;

public class DumpSMS {
    public static String dumpSMS(Context context) {
        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.READ_SMS) != PackageManager.PERMISSION_GRANTED) {
            return "SMS permission not granted";
        }

        StringBuilder sb = new StringBuilder();
        Cursor cursor = context.getContentResolver().query(Uri.parse("content://sms/"), null, null, null, null);
        if (cursor != null) {
            int addressIndex = cursor.getColumnIndex("address");
            int bodyIndex = cursor.getColumnIndex("body");
            int dateIndex = cursor.getColumnIndex("date");

            while (cursor.moveToNext()) {
                if (addressIndex != -1 && bodyIndex != -1 && dateIndex != -1) {
                    String address = cursor.getString(addressIndex);
                    String body = cursor.getString(bodyIndex);
                    String date = cursor.getString(dateIndex);
                    sb.append("From: ").append(address)
                            .append(", Date: ").append(date)
                            .append(", Message: ").append(body).append("\n");
                }
            }
            cursor.close();
        }
        return sb.toString();
    }
}