package com.diya.incometracker;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import DataBase.database;

public class Create_Account_page extends AppCompatActivity {
    private EditText aname,aemail,anumber,apass,acpass;
    private Button btncreate;
    private TextView login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_create_account_page);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            aname = findViewById(R.id.name_account);
            anumber = findViewById(R.id.number_account);
            aemail = findViewById(R.id.email_account);
            apass = findViewById(R.id.password_account);
            acpass = findViewById(R.id.conform_password_account);
            btncreate = findViewById(R.id.create_btn_account);
            login = findViewById(R.id.login_link);


//            button event

            btncreate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String name = aname.getText().toString();
                    String email = aemail.getText().toString();
                    String pass = apass.getText().toString();
                    String corn = acpass.getText().toString();
                    String number = anumber.getText().toString();

                    try {
                        Intent homes = new Intent(Create_Account_page.this, Home_page.class);
                        //  connect with database
                        database db = new database(Create_Account_page.this);
                        db.Insert(name, email,number, pass, corn);
                        startActivity(homes);
                    } catch (Exception e) {
                        Toast.makeText(Create_Account_page.this, "error", Toast.LENGTH_LONG).show();
                    }
                }
            });

//            conform password Checking
            acpass.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    String Check = apass.getText().toString();
                    String con = acpass.getText().toString();
                    if(Check.equals(con)){
                        btncreate.setEnabled(true);
                        //Toast.makeText(Create_Account_page.this,"Password Matched",Toast.LENGTH_LONG).show();
                    }
                    else{
                        btncreate.setEnabled(false);
                        acpass.setError("Password  does not Matched");
                        //Toast.makeText(Create_Account_page.this,"Password  does not Matched",Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {

                }
            });

            login.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent loginp = new Intent(Create_Account_page.this,login_page.class);
                    startActivity(loginp);
                }
            });



            Toast.makeText(this, "Create page", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}