package com.diya.incometracker;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import DataBase.database;
import adapter.custome_adapter_list;
import array.ArrayListFinicial;
import model.custome_model_list;

public class Finicial_Year extends AppCompatActivity {
    private Spinner spinner;
    private ListView flist;
    private Button income,expece;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_finicial_year);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            spinner = findViewById(R.id.finicialspinner);
            flist = findViewById(R.id.list_finicial);
            income = findViewById(R.id.Income_fy_btn);
            expece = findViewById(R.id.Expence_fy_btn);
            List<String> fyList = ArrayListFinicial.getFinancialYears();
            ArrayAdapter<String> fyAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, fyList);
            fyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinner.setAdapter(fyAdapter);



            Calendar calendar = Calendar.getInstance();
            int currentFYStart = (calendar.get(Calendar.MONTH) >= Calendar.APRIL) ? calendar.get(Calendar.YEAR) : calendar.get(Calendar.YEAR) - 1;
            String currentFY = currentFYStart + "-" + (currentFYStart + 1);
            int index = fyList.indexOf(currentFY);
            if (index != -1) {
                spinner.setSelection(index);
            }

            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    String selectedFY = parent.getItemAtPosition(position).toString(); // e.g. "2023-2024"
                    String[] parts = selectedFY.split("-");
                    String startDate = parts[0] + "-04-01";
                    String endDate = parts[1] + "-03-31";
                    database db = new database(Finicial_Year.this);

                    income.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            ArrayList<custome_model_list> data = db.getfinicialyr(true,startDate,endDate);
                            custome_adapter_list adapter = new custome_adapter_list(Finicial_Year.this,R.layout.custome_layout,data);
                            flist.setAdapter(adapter);
                            db.getfinicialyr(true,startDate,endDate);
                        }
                    });
                    expece.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            ArrayList<custome_model_list> data = db.getfinicialyr(false,startDate,endDate);
                            custome_adapter_list adapter = new custome_adapter_list(Finicial_Year.this,R.layout.custome_layout,data);
                            flist.setAdapter(adapter);
                            db.getfinicialyr(true,startDate,endDate);
                        }
                    });
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }

            });

        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}