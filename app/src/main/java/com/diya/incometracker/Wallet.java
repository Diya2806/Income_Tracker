package com.diya.incometracker;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import DataBase.database;

public class Wallet extends AppCompatActivity {
    private TextView daily_profit , daily_loss,daily_total,monthly_profit , monthly_loss,monthly_total,year_profit , year_loss,year_total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_wallet);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            daily_profit = findViewById(R.id.daily_profit);
            daily_loss = findViewById(R.id.daily_Loss);
            daily_total = findViewById(R.id.daily_Wallet);

            monthly_profit = findViewById(R.id.Monthly_profit);
            monthly_loss = findViewById(R.id.Monthly_Loss);
            monthly_total = findViewById(R.id.Monthly_Wallet);

            year_profit = findViewById(R.id.Yearly_profit);
            year_loss = findViewById(R.id.Yearly_Loss);
            year_total = findViewById(R.id.Yearly_Wallet);

            database db = new database(Wallet.this);
//            daily Wallet
            double Profit= db.getTodayTotalAmount(true);
            daily_profit.setText(String.valueOf(Profit));

            double Loss= db.getTodayTotalAmount(false);
            daily_loss.setText(String.valueOf(Loss));

            double Daily_Total = Profit-Loss;
            daily_total.setText(String.valueOf(Daily_Total));

//            Monthly Wallet
            double Profit_month= db.getMontlyTotalAmount(true);
            monthly_profit.setText(String.valueOf(Profit_month));

            double Loss_month= db.getMontlyTotalAmount(false);
            monthly_loss.setText(String.valueOf(Loss_month));

            double Monthly_Total = Profit_month-Loss_month;
            monthly_total.setText(String.valueOf(Monthly_Total));

//            yearly Wallet

            double Profit_yr= db.getMontlyTotalAmount(true);
            year_profit.setText(String.valueOf(Profit_yr));

            double Loss_yr= db.getMontlyTotalAmount(false);
            year_loss.setText(String.valueOf(Loss_yr));

            double yr_Total = Profit_yr-Loss_yr;
            year_total.setText(String.valueOf(yr_Total));


        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}