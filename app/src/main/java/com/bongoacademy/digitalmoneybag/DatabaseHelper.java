package com.bongoacademy.digitalmoneybag;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {



    public DatabaseHelper(@Nullable Context context) {
        super(context, "digital_moneybag", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("create table expense (id INTEGER primary Key autoincrement , amount DOUBLE, reason TEXT, time LONG)");
        db.execSQL("create table income (id INTEGER primary Key autoincrement , amount DOUBLE, reason TEXT, time LONG)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {

        db.execSQL("drop table if exists expense");
        db.execSQL("drop table if exists income");

    }


/////////============================addExpense  Add BDt
    public void  addExpense(double amount, String reason){

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues conval = new ContentValues();
        conval.put("amount",amount);
        conval.put("reason",reason);
        conval.put("time",System.currentTimeMillis());


        db.insert("expense",null,conval);


    }




    /////////============================addIncome  Add BDt
    public void  addIncome(double amount, String reason){

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues conval = new ContentValues();
        conval.put("amount",amount);
        conval.put("reason",reason);
        conval.put("time",System.currentTimeMillis());


        db.insert("income",null,conval);


    }









    /////////============================calculateTotalExpense
    public double calculateTotalExpense(){

        double totalexpense=0;


        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from expense",null);

        if (cursor != null && cursor.getCount()>0){

            while (cursor.moveToNext()){
                double amount=cursor.getDouble(1);

                totalexpense=totalexpense+amount;


            }
        }

        return totalexpense;

    }

    /////////============================calculateTotalIncome
    public double calculateTotalIncome(){

        double total=0;


        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from income",null);

        if (cursor != null && cursor.getCount()>0){

            while (cursor.moveToNext()){
                double amount=cursor.getDouble(1);

                total=total+amount;


            }
        }

        return total;

    }




    /////==================================================

    public Cursor getAllExpense(){

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from expense",null);
        return cursor;


    }


    /////==================================================

    public Cursor getAllIncome(){

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from income",null);
        return cursor;


    }


/////==================================================


    public void deletbyExpense(String id){

        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("delete from expense where id like "+ id);




    }

/////==================================================


    public void deletbyIncome(String id){

        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("delete from income where id like "+ id);




    }
/////==================================================

    public void updateTransaction (String table, int id, double amount, String reason) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", amount);
        values.put("reason", reason);
        db.update(table, values, "id = ?", new String[]{String.valueOf(id)});
    }




    public static class TimeFormatter {
        public static String formatTimestamp(long timestamp) {
            // Convert milliseconds to date
            Date date = new Date(timestamp);

            // Define the format (change as needed)
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault());

            // Return formatted date
            return sdf.format(date);
        }
    }



}
