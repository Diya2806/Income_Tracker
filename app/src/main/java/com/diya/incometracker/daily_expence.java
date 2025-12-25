package com.diya.incometracker;


import android.os.Bundle;

import android.view.View;
import android.widget.Button;

import android.widget.ListView;

import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import DataBase.database;
import adapter.custome_adapter_list;
import model.custome_model_list;


public class daily_expence extends AppCompatActivity {
    private ListView daily_list;
    private Button incom, expence;
    private TextView total;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_daily_expence);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            daily_list = findViewById(R.id.daily_list);
            incom = findViewById(R.id.Income_btn);
            expence = findViewById(R.id.Expence_btn);
            total = findViewById(R.id.Daily_total_amount);
            database db = new database(daily_expence.this);


            incom.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ArrayList<custome_model_list> data = db.getAllData(true); // your data function
                    custome_adapter_list adapter = new custome_adapter_list(daily_expence.this,R.layout.custome_layout,data);
                    daily_list.setAdapter(adapter);
                    db.getAllData(true);

                    double totalAmount= db.getTodayTotalAmount(true);
                    total.setText(String.valueOf(totalAmount));

                }
            });

            expence.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ArrayList<custome_model_list> exdata = db.getAllData(false); // your data function
                    custome_adapter_list adapter = new custome_adapter_list(daily_expence.this,R.layout.custome_layout,exdata);
                    daily_list.setAdapter(adapter);
                    db.getAllData(false);
                    double totalAmount= db.getTodayTotalAmount(false);
                    total.setText(String.valueOf(totalAmount));
                }
            });


        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }

    }
}