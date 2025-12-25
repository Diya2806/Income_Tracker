package com.diya.incometracker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import DataBase.database;
import model.model_id;

public class Home_page extends AppCompatActivity {
    private CardView pluse , dec , daily , month ,year , category , account , wallet , finical;
    private TextView id;
    private  static  final String SessionKey = "UserId";
    SharedPreferences session;
    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        pluse = findViewById(R.id.in_pluse);
        dec = findViewById(R.id.in_dec);
        daily = findViewById(R.id.daily_view);
        month = findViewById(R.id.month_view);
        year = findViewById(R.id.year_view);
        id = findViewById(R.id.home_id);
        category = findViewById(R.id.category);
        account = findViewById(R.id.accountcard);
        wallet = findViewById(R.id.walletcard);
        finical = findViewById(R.id.Finicialcard);

        session = getSharedPreferences(SessionKey, Context.MODE_PRIVATE);
    if(session != null) {
        String Id = session.getString("ID", null);
        //id.setText(Id);
        database db = new database(Home_page.this);
        model_id model = db.getIds(String.valueOf(Id));
        id.setText(model.getName());
    }


        pluse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent plusein = new Intent(Home_page.this,income_add.class);
                startActivity(plusein);
            }
        });
        dec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent decin = new Intent(Home_page.this , income_dec.class);
                startActivity(decin);
            }
        });
        daily.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent dailyex = new Intent(Home_page.this, daily_expence.class);
                startActivity(dailyex);
            }
        });
        month.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent monthex = new Intent(Home_page.this, Montly_expence.class);
                startActivity(monthex);
            }
        });
        year.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent yearlyex = new Intent(Home_page.this, yearly_expence.class);
                startActivity(yearlyex);
            }
        });

        category.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent category = new Intent(Home_page.this , com.diya.incometracker.category.class);
                startActivity(category);
            }
        });
        account.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent Accountpage = new Intent(Home_page.this , Account_page.class);
                startActivity(Accountpage);
            }
        });
        wallet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent Wallet = new Intent(Home_page.this , com.diya.incometracker.Wallet.class);
                startActivity(Wallet);
            }
        });

        finical.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent Finicial = new Intent(Home_page.this, Finicial_Year.class);
                startActivity(Finicial);
            }
        });

        //Toast.makeText(this, "home_page", Toast.LENGTH_SHORT).show();
    }
}