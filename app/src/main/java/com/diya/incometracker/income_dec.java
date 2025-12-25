package com.diya.incometracker;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import DataBase.database;

public class income_dec extends AppCompatActivity {
    private Button dec_btn;
    private EditText Name,Amount,Notes;
    private Spinner dec_type , cat_type;
    private  static  final String SessionKey = "UserId";
    SharedPreferences session;

    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_income_dec);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            Name = findViewById(R.id.expence_name);
            Amount = findViewById(R.id.expence);
            dec_btn = findViewById(R.id.expence_btn);
            cat_type = findViewById(R.id.expence_cat_type);
            dec_type = findViewById(R.id.expence_Acc_type);
            Notes = findViewById(R.id.note);
            Name = findViewById(R.id.expence_name);
            session = getSharedPreferences(SessionKey, Context.MODE_PRIVATE);


            try {
                database db = new database(income_dec.this);

                ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                ArrayAdapter<String> adapter1 = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                adapter.addAll(db.getAllAccountTypes());
                adapter1.addAll(db.getAllCategoryTypes());
                dec_type.setAdapter(adapter);
                cat_type.setAdapter(adapter1);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            dec_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {

                        if (session != null) {
                            String Id = session.getString("ID", null);

                            // Safely handle income input
                            String incomeText = Amount.getText().toString().trim();
                            if (incomeText.isEmpty()) {
                                Toast.makeText(income_dec.this, "Please enter income amount", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            double Amounts;
                            try {
                                Amounts = Double.parseDouble(incomeText);
                            } catch (NumberFormatException e) {
                                Toast.makeText(income_dec.this, "Invalid number format", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            String notes = Notes.getText().toString();
                            String name = Name.getText().toString();
                            String Category = cat_type.getSelectedItem().toString();
                            String Account = dec_type.getSelectedItem().toString();
                            database db = new database(income_dec.this);
//                            db.IncomeDebitCreditInsert(Id, salary, true, notes);
                            db.InsertIETbl(Id,name,Amounts,Category,Account,notes,false);

                            Intent daily = new Intent(income_dec.this , daily_expence.class);
                            startActivity(daily);
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }



                }
            });


        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}