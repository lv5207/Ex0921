package com.example.ex0921;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private Button btnAlert;
    private Button btnAlertMedia;
    private Button btnAlertMediaClose;
    private Button btnChangeTwo;
    private Button btnChangeThree;
    private AlertDialog.Builder alert1;
    private AlertDialog.Builder alert2;
    private AlertDialog.Builder alert3;
    private AlertDialog.Builder alert4;
    private AlertDialog.Builder alert5;
    private LinearLayout llMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        llMain = findViewById(R.id.llMain);
        btnAlert = findViewById(R.id.btnAlert);
        btnAlertMedia = findViewById(R.id.btnAlertMedia);
        btnAlertMediaClose = findViewById(R.id.btnAlertMediaClose);
        btnChangeTwo = findViewById(R.id.btnChangeTwo);
        btnChangeThree = findViewById(R.id.btnChangeThree);

        alert1 = new AlertDialog.Builder(this);
        alert2 = new AlertDialog.Builder(this);
        alert3 = new AlertDialog.Builder(this);
        alert4 = new AlertDialog.Builder(this);
        alert5 = new AlertDialog.Builder(this);

        alert1.setTitle("Alert 1");
        alert1.setMessage("Alert 1");

        alert2.setTitle("Alert 2");
        alert2.setMessage("Alert 2");
        alert2.setIcon(R.drawable.ic_launcher_background);

        alert3.setTitle("Alert 3");
        alert3.setMessage("Alert 3");
        alert3.setIcon(R.drawable.ic_launcher_background);
        alert3.setNeutralButton("Close Alert", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });

        alert4.setTitle("Alert 4");
        alert4.setMessage("Alert 4");
        alert4.setPositiveButton("Change Background Color", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                changeBackgroundRandom();
            }
        });
        alert4.setNegativeButton("Close Alert", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });

        alert5.setTitle("Alert 5");
        alert5.setMessage("Alert 5");
        alert5.setPositiveButton("Change Background Color", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                changeBackgroundRandom();
            }
        });
        alert5.setNegativeButton("Close Alert", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        alert5.setNeutralButton("Change Background To White", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                llMain.setBackgroundColor(Color.WHITE);
            }
        });

        btnAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog ad = alert1.create();
                ad.show();
            }
        });

        btnAlertMedia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog ad = alert2.create();
                ad.show();
            }
        });

        btnAlertMediaClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog ad = alert3.create();
                ad.show();
            }
        });

        btnChangeTwo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog ad = alert4.create();
                ad.show();
            }
        });

        btnChangeThree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog ad = alert5.create();
                ad.show();
            }
        });
    }

    public void changeBackgroundRandom()
    {
        Random random = new Random();
        int color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        llMain.setBackgroundColor(color);
    }
}