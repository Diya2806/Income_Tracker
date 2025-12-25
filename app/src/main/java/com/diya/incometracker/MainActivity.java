package com.diya.incometracker;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Timer;

public class MainActivity extends AppCompatActivity {
private LinearLayout ly;
private ProgressBar progressBar;
private CountDownTimer timer;
private int count=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_main);
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
            ly = findViewById(R.id.main);
            progressBar = findViewById(R.id.progress);
            timer = new CountDownTimer(1000000000,100) {
                @Override
                public void onTick(long millisUntilFinished) {
                    progressBar.setProgress(count);
                    count++;
                    if(count>100){
                        Intent i =new Intent(MainActivity.this,login_page.class);
                        timer.cancel();
                        Toast.makeText(MainActivity.this, "Loading Completed", Toast.LENGTH_LONG).show();
                        startActivity(i);
                        finish();
                    }
                }

                @Override
                public void onFinish() {

                }
            };
            timer.start();


        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }

    }
}