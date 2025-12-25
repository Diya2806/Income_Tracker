    package DataBase;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Color;

import android.view.Gravity;

import android.widget.CheckBox;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import model.custome_model_list;
import model.model_id;

public class database {

    SQLiteDatabase db;
    Cursor ds;
    private Context context;
    public database(Context context) {
        this.context = context;
    }

    public void MyCon() {
//        db = openOrCreateDatabase("mytest2806" , MODE_PRIVATE ,null);
        db = context.openOrCreateDatabase("Logindata", Context.MODE_PRIVATE, null);

    }

    public void CreateRegTbl() {
        db.execSQL("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, name, email, number , password , cornform )");

    }

    public void Insert(String name, String email, String number, String password, String cornform) {
        String Qurey = "INSERT INTO users (name,email,number,password,cornform) VALUES(?,?,?,?,?)";
        MyCon();
        CreateRegTbl();
        db.execSQL(Qurey, new String[]{name, email, number, password, cornform});
        db.close();
    }


    public int login(String email, String password) {
        try {
            String Qureys = "SELECT * FROM users WHERE email=? and password=?";
            MyCon();
            ds = db.rawQuery(Qureys, new String[]{email, password});
            if (ds.moveToFirst()) {
                int id = ds.getInt(0);
                db.close();
                ds.close();
                return id;
            } else {
                db.close();
                ds.close();
                return 0;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

//   catch id from data base for home page

    public model_id getIds(String id) {
        MyCon();

        String Qurey = "SELECT * FROM users WHERE id=?";
        ds = db.rawQuery(Qurey, new String[]{id});

        try {
            model_id model = new model_id();
            if (ds.moveToFirst()) {
                model.setId(ds.getInt(0));
                model.setEmail(ds.getString(2));
                model.setName(ds.getString(1));
                model.setNumber(ds.getInt(3));
            }
            return model;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }



//    create income tbl
    public void IETbl(){
        db.execSQL("CREATE TABLE IF NOT EXISTS IETbl (TEId INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,UserId INTEGER,Name String,Amount Decimal(18,2), Category String , Account String ,notes VARCHAR , Credit Boolean,EntryDate Datetime)");
    }
    public void InsertIETbl(String UserId, String Name, Double Amount , String Category , String Account, String notes,Boolean Credit){
        MyCon();
        IETbl();
        String Qurey = "INSERT INTO IETbl (UserId,Name,Amount,Category,Account,notes,Credit,EntryDate) VALUES(?,?,?,?,?,?,?,DATE('now'))";
        db.execSQL(Qurey,new String[]{UserId,Name,String.valueOf(Amount),Category,Account,notes,Credit ? "1":"0"});
        db.close();
    }

    public ArrayList<custome_model_list> getAllData(boolean Credit) {
        MyCon();
        ArrayList<custome_model_list> list = new ArrayList<>();

       // Cursor cursor = db.rawQuery("SELECT TEId, Name, Category,Account, Notes, EntryDate, Amount FROM IETbl WHERE Credit = '1' AND EntryDate = DATE('now')", null);
        Cursor cursor = db.rawQuery("SELECT TEId, Name, Category, Account, Notes, EntryDate, Amount FROM IETbl WHERE Credit = ? AND EntryDate = DATE('now')", new String[]{Credit ? "1" : "0"});
        if (cursor != null && cursor.moveToFirst()) {
            do {

                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String account = cursor.getString(3);
                String category = cursor.getString(2);
                String notes = cursor.getString(4);
                String date = cursor.getString(5);
                double amount = cursor.getDouble(6);

                list.add(new custome_model_list(id, name,  category, account, notes, date, amount));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public ArrayList<custome_model_list> getMonth(boolean Credit) {
        MyCon();
        ArrayList<custome_model_list> list = new ArrayList<>();

        // Cursor cursor = db.rawQuery("SELECT TEId, Name, Category,Account, Notes, EntryDate, Amount FROM IETbl WHERE Credit = '1' AND EntryDate = DATE('now')", null);
        Cursor cursor = db.rawQuery("SELECT TEId, Name, Category, Account, Notes, EntryDate, Amount FROM IETbl WHERE Credit = ? AND strftime('%Y-%m', EntryDate) = strftime('%Y-%m', 'now')", new String[]{Credit ? "1" : "0"});
        if (cursor != null && cursor.moveToFirst()) {
            do {

                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String account = cursor.getString(3);
                String category = cursor.getString(2);
                String notes = cursor.getString(4);
                String date = cursor.getString(5);
                double amount = cursor.getDouble(6);

                list.add(new custome_model_list(id, name,  category, account, notes, date, amount));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }


    public ArrayList<custome_model_list> getyr(boolean Credit) {
        MyCon();
        ArrayList<custome_model_list> list = new ArrayList<>();

        // Cursor cursor = db.rawQuery("SELECT TEId, Name, Category,Account, Notes, EntryDate, Amount FROM IETbl WHERE Credit = '1' AND EntryDate = DATE('now')", null);
        Cursor cursor = db.rawQuery("SELECT TEId, Name, Category, Account, Notes, EntryDate, Amount FROM IETbl WHERE Credit = ? AND strftime('%Y', EntryDate) = strftime('%Y', 'now')", new String[]{Credit ? "1" : "0"});
        if (cursor != null && cursor.moveToFirst()) {
            do {

                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String account = cursor.getString(3);
                String category = cursor.getString(2);
                String notes = cursor.getString(4);
                String date = cursor.getString(5);
                double amount = cursor.getDouble(6);

                list.add(new custome_model_list(id, name,  category, account, notes, date, amount));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
    public double getTodayTotalAmount(boolean Credit) {
        MyCon();
        double total = 0;

        Cursor cursor = db.rawQuery(
                "SELECT SUM(Amount) FROM IETbl WHERE Credit = ? AND EntryDate = DATE('now')",
                new String[]{Credit ? "1" : "0"}
        );

        if (cursor != null && cursor.moveToFirst()) {
            total = cursor.getDouble(0);
            cursor.close();
        }

        db.close();
        return total;
    }
    public double getMontlyTotalAmount(boolean Credit) {
        MyCon();
        double Mtotal = 0;

        Cursor cursor = db.rawQuery(
                "SELECT SUM(Amount) FROM IETbl WHERE Credit = ? AND strftime('%Y-%m', EntryDate) = strftime('%Y-%m', 'now')",
                new String[]{Credit ? "1" : "0"}
        );

        if (cursor != null && cursor.moveToFirst()) {
            Mtotal = cursor.getDouble(0);
            cursor.close();
        }

        db.close();
        return Mtotal;
    }
    public double getYrTotalAmount(boolean Credit) {
        MyCon();
        double Mtotal = 0;

        Cursor cursor = db.rawQuery(
                "SELECT SUM(Amount) FROM IETbl WHERE Credit = ? AND strftime('%Y', EntryDate) = strftime('%Y', 'now')",
                new String[]{Credit ? "1" : "0"}
        );

        if (cursor != null && cursor.moveToFirst()) {
            Mtotal = cursor.getDouble(0);
            cursor.close();
        }

        db.close();
        return Mtotal;
    }

    public ArrayList<custome_model_list> getfinicialyr(boolean Credit,String start, String end) {
        MyCon();
        ArrayList<custome_model_list> list = new ArrayList<>();

        // Cursor cursor = db.rawQuery("SELECT TEId, Name, Category,Account, Notes, EntryDate, Amount FROM IETbl WHERE Credit = '1' AND EntryDate = DATE('now')", null);
        Cursor cursor = db.rawQuery("SELECT TEId, Name, Category, Account, Notes, EntryDate, Amount FROM IETbl WHERE Credit = ? AND EntryDate BETWEEN ? AND ?", new String[]{Credit ? "1" : "0", start, end});
        if (cursor != null && cursor.moveToFirst()) {
            do {

                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String account = cursor.getString(3);
                String category = cursor.getString(2);
                String notes = cursor.getString(4);
                String date = cursor.getString(5);
                double amount = cursor.getDouble(6);

                list.add(new custome_model_list(id, name,  category, account, notes, date, amount));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
    //    category table
    public void CategoryTbl() {
        try {
            db.execSQL("CREATE TABLE IF NOT EXISTS CategoryTbl (CID INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, category varchar , iscredit Boolean , EntryDate Datetime)");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void CategoryInsert(String category, Boolean iscredit) {

        MyCon();
        CategoryTbl();
        String CQurey = "INSERT INTO CategoryTbl (category,iscredit,EntryDate) VALUES(?,?,DATE('now'))";

        db.execSQL(CQurey, new String[]{category, iscredit ? "1" : "0"});
        db.close();
    }

    //check category Table is exit
    public void checktble(SQLiteDatabase db) {
        Cursor cursor = null;
        try {
            // Check if table exists
            cursor = db.rawQuery(
                    "SELECT name FROM sqlite_master WHERE type='table' AND name='CategoryTbl'",
                    null
            );

            if (cursor != null && cursor.moveToFirst()) {
                // Toast.makeText(context, "Table 'CategoryTbl' already exists.", Toast.LENGTH_SHORT).show();
            } else {
                CategoryTbl();
            }
        } catch (Exception e) {
            Toast.makeText(context, "error", Toast.LENGTH_SHORT).show();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public void fillCategoryTable(TableLayout tableLayout) {
        MyCon();  // Open DB connection
        int childCount = tableLayout.getChildCount();
        if (childCount > 1) {
            tableLayout.removeViews(1, childCount - 1);
        }
        checktble(db);
        ds = db.rawQuery("SELECT * FROM CategoryTbl", null);

        if (ds.moveToFirst()) {
            do {
                TableRow row = new TableRow(context);
                row.setPadding(10, 10, 10, 10);

                // ID column
                TextView tvId = new TextView(context);
                tvId.setText(String.valueOf(ds.getInt(0)));
                tvId.setGravity(Gravity.CENTER);
                tvId.setTextColor(Color.BLACK);
                tvId.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                row.addView(tvId);

                // Category column
                TextView tvCategory = new TextView(context);
                tvCategory.setText(ds.getString(1));
                tvCategory.setGravity(Gravity.CENTER);
                tvCategory.setTextColor(Color.BLACK);
                tvCategory.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                row.addView(tvCategory);

                // Credit column (boolean stored as int 0/1)
                TextView tvCredit = new TextView(context);
                int creditInt = ds.getInt(2);
                tvCredit.setText(creditInt == 1 ? "Yes" : "No");
                tvCredit.setGravity(Gravity.CENTER);
                tvCredit.setTextColor(Color.BLACK);
                tvCredit.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                row.addView(tvCredit);

                // Date column
                TextView tvDate = new TextView(context);
                tvDate.setText(ds.getString(3));
                tvDate.setGravity(Gravity.CENTER);
                tvDate.setTextColor(Color.BLACK);
                tvDate.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                row.addView(tvDate);

                CheckBox tvaction = new CheckBox(context);
                tvaction.isChecked();
                tvaction.setGravity(Gravity.RELATIVE_HORIZONTAL_GRAVITY_MASK);
                tvaction.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
                row.addView(tvaction);


                tableLayout.addView(row);

            } while (ds.moveToNext());
        }

        ds.close();
        db.close();
    }

    public boolean isCategoryExists(String categoryName) {
        MyCon();
        String trimmedLowerName = categoryName.trim().toLowerCase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM CategoryTbl WHERE LOWER(TRIM(category)) = ?",
                new String[]{trimmedLowerName}
        );

        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();
        return exists;
    }

    public void deleteCategoryById(int cid) {
        MyCon();
        String Qurey = "DELETE FROM CategoryTbl WHERE CID = ?";
        db.execSQL(Qurey, new Integer[]{cid});
        db.close();
    }

    //    add account
    public void AccountTbl() {
        db.execSQL("CREATE TABLE IF NOT EXISTS AccountTbl (AID INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, Type varchar ,  EntryDate Datetime)");
    }

    public void InsertAccountData(String Type) {
        MyCon();
        AccountTbl();
        String CQurey = "INSERT INTO AccountTbl (Type,EntryDate) VALUES(?,DATE('now'))";
        db.execSQL(CQurey, new String[]{Type});
        db.close();
    }

    public void checkAccountTable() {
        MyCon();
        Cursor cursor = null;
        try {
            cursor = db.rawQuery(
                    "SELECT name FROM sqlite_master WHERE type='table' AND name='AccountTbl'",
                    null
            );

            if (cursor == null || !cursor.moveToFirst()) {
                AccountTbl();  // Create table if not exists
            }
        } catch (Exception e) {
            Toast.makeText(context, "Error checking AccountTbl: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        } finally {
            if (cursor != null) {
                cursor.close();
            }

        }
    }


    public Cursor showAccountData() {
        MyCon();
        return db.rawQuery("SELECT * FROM AccountTbl", null);
    }

    public void populateAccountTable(TableLayout acCtableLayout) {

        checkAccountTable();
        ds = db.rawQuery("SELECT * FROM AccountTbl", null);

        int childCount = acCtableLayout.getChildCount();
        if (childCount > 1) {
            acCtableLayout.removeViews(1, childCount - 1);
        }
        if (ds.getCount() == 0) {
            Toast.makeText(context, "No accounts found", Toast.LENGTH_SHORT).show();
            ds.close();
            return;
        }


        while (ds.moveToNext()) {
            TableRow tr = new TableRow(context);
            tr.setPadding(10, 10, 10, 10);

            TextView id = new TextView(context);
            id.setText(String.valueOf(ds.getInt(0)));
            id.setTextColor(Color.BLACK);
            id.setGravity(Gravity.CENTER);
            id.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));

            tr.addView(id);

            TextView type = new TextView(context);
            type.setText(ds.getString(1));
            type.setTextColor(Color.BLACK);
            type.setGravity(Gravity.CENTER);
            type.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));

            tr.addView(type);

            TextView date = new TextView(context);
            date.setText(ds.getString(2));
            date.setTextColor(Color.BLACK);
            date.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));

            date.setGravity(Gravity.CENTER);
            tr.addView(date);

            CheckBox cb = new CheckBox(context);
            cb.isChecked();
            tr.addView(cb);
            cb.setGravity(Gravity.RELATIVE_HORIZONTAL_GRAVITY_MASK);
            cb.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));


            acCtableLayout.addView(tr);
        }
        ds.close();
        db.close();
    }

    public void deleteAccountById(int aid) {
        MyCon();
        String Qurey = "DELETE FROM AccountTbl WHERE AID = ?";
        db.execSQL(Qurey, new Integer[]{aid});
        db.close();
    }

    public List<String> getAllAccountTypes() {
        List<String> accountList = new ArrayList<>();
        MyCon(); // Open DB

        ds = db.rawQuery("SELECT Type FROM AccountTbl", null);

        if (ds.moveToFirst()) {
            do {
                String type = ds.getString(0);
                accountList.add(type);
            } while (ds.moveToNext());
        }

        ds.close();
        db.close();
        return accountList;
    }
    public List<String> getAllCategoryTypes() {
        List<String> catewgorytList = new ArrayList<>();
        MyCon(); // Open DB

        ds = db.rawQuery("SELECT category FROM CategoryTbl", null);

        if (ds.moveToFirst()) {
            do {
                String type = ds.getString(0);
                catewgorytList.add(type);
            } while (ds.moveToNext());
        }

        ds.close();
        db.close();
        return catewgorytList;
    }

    public boolean isAccountExists(String typeName) {
        MyCon();
        String trimmedLowerName = typeName.trim().toLowerCase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM AccountTbl WHERE LOWER(TRIM(Type)) = ?",
                new String[]{trimmedLowerName}
        );

        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();
        return exists;
    }

}
