package com.diya.incometracker;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



import DataBase.database;


public class income_add extends AppCompatActivity {
    private EditText income,note , name;
    private Button income_btn;
    private Spinner income_ACC_type , income_cat_type;
    private  static  final String SessionKey = "UserId";
    SharedPreferences session;
//    database db;
    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_income_add);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
//            initialize the value
            income = findViewById(R.id.income_salary);
            income_btn = findViewById(R.id.income_btn);
            income_ACC_type = findViewById(R.id.income_Acc_type);
            income_cat_type = findViewById(R.id.income_cat_type);
            name = findViewById(R.id.income_name);
            note = findViewById(R.id.income_note);
            name = findViewById(R.id.income_name);
            session = getSharedPreferences(SessionKey, Context.MODE_PRIVATE);

            try {
                database db = new database(income_add.this);

                ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                ArrayAdapter<String> adapter1 = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                adapter.addAll(db.getAllAccountTypes());
                adapter1.addAll(db.getAllCategoryTypes());

                income_ACC_type.setAdapter(adapter);
                income_cat_type.setAdapter(adapter1);


            } catch (Exception e) {
                throw new RuntimeException(e);
            }



            income_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {

                        if (session != null) {
                            String Id = session.getString("ID", null);

                            // Safely handle income input
                            String incomeText = income.getText().toString().trim();
                            if (incomeText.isEmpty()) {
                                Toast.makeText(income_add.this, "Please enter income amount", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            double salary;
                            try {
                                salary = Double.parseDouble(incomeText);
                            } catch (NumberFormatException e) {
                                Toast.makeText(income_add.this, "Invalid number format", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            String notes = note.getText().toString();
                            String Name =name.getText().toString();
                            String Category = income_cat_type.getSelectedItem().toString();
                            String Account = income_ACC_type.getSelectedItem().toString();
                            database db = new database(income_add.this);
//                            db.IncomeDebitCreditInsert(Id, salary, true, notes);
                            db.InsertIETbl(Id,Name,salary,Category,Account,notes,true);

                            Intent daily = new Intent(income_add.this, daily_expence.class);
                            startActivity(daily);
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}