package com.diya.incometracker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import DataBase.database;
import model.model_id;

public class login_page extends AppCompatActivity {
    private Button btn;
    private TextView text;
    private EditText user,pass;
    private  static  final String SessionKey = "UserId";
    SharedPreferences session;
    public void AlertBox()
    {
        AlertDialog.Builder alert = new AlertDialog.Builder(login_page.this);
        alert.setMessage("Do You Want to Close App?");
        alert.setTitle("Alert Box");
        alert.setCancelable(true);
        alert.setPositiveButton("Yes",(DialogInterface.OnClickListener)(dialog, which)->{
            finish();
        });
        alert.setNegativeButton("No",(DialogInterface.OnClickListener)(dialog,which)->{
            dialog.cancel();
        });

        AlertDialog alertDialog  = alert.create();
        alertDialog.show();
    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_login_page);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            btn = findViewById(R.id.login_btn);
            text = findViewById(R.id.text_link);
            user= findViewById(R.id.user_input);
            pass = findViewById(R.id.password_input);

            session = getSharedPreferences(SessionKey, Context.MODE_PRIVATE);

            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    String uname = user.getText().toString();
                    String passw = pass.getText().toString();




                    database db = new database(login_page.this);
                    int id= db.login(uname,passw);
                    if(id > 0){

                        btn.setEnabled(true);
                        Toast.makeText(login_page.this,"",Toast.LENGTH_SHORT).show();


                        // Session
                        SharedPreferences.Editor editor = session.edit();
                        editor.putString("ID",String.valueOf(id));
                        editor.apply();

                        Intent home = new Intent(login_page.this,Home_page.class);
                        startActivity(home);
                    }
                    else{
                        btn.setEnabled(false);
                        Toast.makeText(login_page.this,"Please Enter Valid id & pass",Toast.LENGTH_SHORT).show();
                    }
                }
            });
            text.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent account = new Intent(login_page.this,Create_Account_page.class);
                    startActivity(account);
                }
            });


        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
//        super.onBackPressed();
        AlertBox();
    }
}