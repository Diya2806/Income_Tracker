package com.diya.incometracker;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import DataBase.database;

public class Account_page extends AppCompatActivity {
private TableLayout ACCtableLayout;
private TableRow row;
private TextView Aid,Atype, Adate,Aaction;
private Button account , delete_account;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_account_page);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            ACCtableLayout = findViewById(R.id.account_tablelayout);
            account = findViewById(R.id.Accountbtn);
            Aid = findViewById(R.id.ACCid);
            Atype = findViewById(R.id.ACCtype);
            Adate = findViewById(R.id.ACCdate);
            delete_account = findViewById(R.id.Accountdeletebtn);

            int rowCount = ACCtableLayout.getChildCount();
            String selectedId = null;

//            get Intent
            Intent ib = getIntent();
            String types = ib.getStringExtra("AType");
            database db = new database(Account_page.this);
//            db.InsertAccountData(types);

            db.populateAccountTable(ACCtableLayout);


            account.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent add_acc = new Intent(Account_page.this,ADD_Account_Details.class);
                    startActivity(add_acc);
                }
            });
            delete_account.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int rowCount = ACCtableLayout.getChildCount();
                    String selectedId = null;

                    boolean anyChecked = false;
                    // Skip row 0 if it's a header
                    for (int i = 1; i < rowCount; i++) {
                        TableRow row = (TableRow) ACCtableLayout.getChildAt(i);

                        // Checkbox is at index 4 (as per your fillCategoryTable)
                        CheckBox checkBox = (CheckBox) row.getChildAt(3);

                        if (checkBox.isChecked()) {

                            anyChecked = true;

                            TextView idTextView = (TextView) row.getChildAt(0); // ID is in first column
                            int cid = Integer.parseInt(idTextView.getText().toString());

                            db.deleteAccountById(cid);
                        }
                    }

                    if (anyChecked) {
                        Toast.makeText(Account_page.this, "Selected categories deleted", Toast.LENGTH_SHORT).show();
                       // db.fillCategoryTable(tableLayout);  // Refresh table after deletion
                        db.populateAccountTable(ACCtableLayout);
                    } else {
                        Toast.makeText(Account_page.this, "No category selected", Toast.LENGTH_SHORT).show();
                    }
                }
            });

        } catch (Exception e) {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }
    }
}