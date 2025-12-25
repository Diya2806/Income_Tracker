package com.diya.incometracker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import DataBase.database;
import adapter.custome_adapter_list;
import model.custome_model_list;

public class Montly_expence extends AppCompatActivity {

    private ListView list_moth;
    private Button income,expence;
    private TextView total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_montly_expence);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });

            list_moth = findViewById(R.id.monthly_list);
            income = findViewById(R.id.Income_mo_btn);
            expence = findViewById(R.id.Expence_mo_btn);
            total = findViewById(R.id.Monthly_total_amount);

            database db = new database(Montly_expence.this);

            income.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ArrayList<custome_model_list> data = db.getMonth(true); // your data function
                    custome_adapter_list adapter = new custome_adapter_list(Montly_expence.this,R.layout.custome_layout,data);
                    list_moth.setAdapter(adapter);
                    db.getMonth(true);

                    double totalAmount= db.getMontlyTotalAmount(true);
                    total.setText(String.valueOf(totalAmount));
                }
            });
            expence.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ArrayList<custome_model_list> data = db.getMonth(false); // your data function
                    custome_adapter_list adapter = new custome_adapter_list(Montly_expence.this,R.layout.custome_layout,data);
                    list_moth.setAdapter(adapter);
                    db.getMonth(false);

                    double totalAmount= db.getMontlyTotalAmount(false);
                    total.setText(String.valueOf(totalAmount));
                }
            });
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}