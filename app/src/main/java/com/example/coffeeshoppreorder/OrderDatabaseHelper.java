package com.example.coffeeshoppreorder;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class OrderDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "coffeeshop.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_ORDERS = "orders";
    public static final String COL_ID = "id";
    public static final String COL_CUSTOMER_NAME = "customer_name";
    public static final String COL_MENU_ITEM = "menu_item";
    public static final String COL_SERVING_TYPE = "serving_type";
    public static final String COL_ADDONS = "addons";
    public static final String COL_SWEETNESS = "sweetness";
    public static final String COL_NOTES = "notes";
    public static final String COL_TOTAL_PRICE = "total_price";

    // Model sederhana untuk menampung satu baris data pesanan
    public static class OrderItem {
        public int id;
        public String customerName;
        public String menuItem;
        public String servingType;
        public String addons;
        public int sweetness;
        public String notes;
        public int totalPrice;

        public OrderItem(int id, String customerName, String menuItem, String servingType,
                         String addons, int sweetness, String notes, int totalPrice) {
            this.id = id;
            this.customerName = customerName;
            this.menuItem = menuItem;
            this.servingType = servingType;
            this.addons = addons;
            this.sweetness = sweetness;
            this.notes = notes;
            this.totalPrice = totalPrice;
        }
    }

    public OrderDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_ORDERS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_CUSTOMER_NAME + " TEXT NOT NULL, "
                + COL_MENU_ITEM + " TEXT NOT NULL, "
                + COL_SERVING_TYPE + " TEXT NOT NULL, "
                + COL_ADDONS + " TEXT, "
                + COL_SWEETNESS + " INTEGER, "
                + COL_NOTES + " TEXT, "
                + COL_TOTAL_PRICE + " INTEGER"
                + ")";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        onCreate(db);
    }

    public long insertOrder(String customerName, String menuItem, String servingType,
                            String addons, int sweetness, String notes, int totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_CUSTOMER_NAME, customerName);
        values.put(COL_MENU_ITEM, menuItem);
        values.put(COL_SERVING_TYPE, servingType);
        values.put(COL_ADDONS, addons);
        values.put(COL_SWEETNESS, sweetness);
        values.put(COL_NOTES, notes);
        values.put(COL_TOTAL_PRICE, totalPrice);

        long id = db.insert(TABLE_ORDERS, null, values);
        db.close();
        return id;
    }

    public List<OrderItem> getAllOrders() {
        List<OrderItem> orderList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ORDERS + " ORDER BY " + COL_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_CUSTOMER_NAME));
                String menu = cursor.getString(cursor.getColumnIndexOrThrow(COL_MENU_ITEM));
                String serving = cursor.getString(cursor.getColumnIndexOrThrow(COL_SERVING_TYPE));
                String addons = cursor.getString(cursor.getColumnIndexOrThrow(COL_ADDONS));
                int sweetness = cursor.getInt(cursor.getColumnIndexOrThrow(COL_SWEETNESS));
                String notes = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTES));
                int price = cursor.getInt(cursor.getColumnIndexOrThrow(COL_TOTAL_PRICE));

                orderList.add(new OrderItem(id, name, menu, serving, addons, sweetness, notes, price));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return orderList;
    }

    public int deleteOrderById(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_ORDERS, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }
}