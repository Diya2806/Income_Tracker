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

public class yearly_expence extends AppCompatActivity {
    private ListView yr_list;
    private Button income,expence;
    private TextView total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_yearly_expence);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            yr_list = findViewById(R.id.yearly_list);
            income = findViewById(R.id.Income_yr_btn);
            expence = findViewById(R.id.Expence_yr_btn);
            total = findViewById(R.id.yr_total_amount);

            database db = new database(yearly_expence.this);

            income.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ArrayList<custome_model_list> data = db.getyr(true); // your data function
                    custome_adapter_list adapter = new custome_adapter_list(yearly_expence.this,R.layout.custome_layout,data);
                    yr_list.setAdapter(adapter);
                    db.getyr(true);

                    double totalAmount= db.getYrTotalAmount(true);
                    total.setText(String.valueOf(totalAmount));
                }
            });
            expence.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ArrayList<custome_model_list> data = db.getyr(false); // your data function
                    custome_adapter_list adapter = new custome_adapter_list(yearly_expence.this,R.layout.custome_layout,data);
                    yr_list.setAdapter(adapter);
                    db.getyr(false);
                    double totalAmount= db.getYrTotalAmount(false);
                    total.setText(String.valueOf(totalAmount));
                }
            });
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}