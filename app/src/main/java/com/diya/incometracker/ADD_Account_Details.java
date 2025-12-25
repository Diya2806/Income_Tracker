package com.diya.incometracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import DataBase.database;

public class ADD_Account_Details extends AppCompatActivity {
    private EditText type;
    private Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_add_account_details);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            type = findViewById(R.id.acctype);
            btn = findViewById(R.id.addbtn);

            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String data = type.getText().toString();

                    Intent account =  new Intent(ADD_Account_Details.this , Account_page.class);
                    account.putExtra("AType",data);
                    database db = new database(ADD_Account_Details.this);

                    if(db.isAccountExists(data)){
                        Toast.makeText(ADD_Account_Details.this, "Account already exists", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    else {
                        db.InsertAccountData(data);
                        startActivity(account);
                    }
                }
            });
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}