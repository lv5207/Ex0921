package com.example.ex0921;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private LinearLayout llMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        llMain = findViewById(R.id.llMain);
    }

    public void alert(View view)
    {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Alert 1");
        adb.setMessage("This alert only shows a message.\nSimply click out to dismiss this alert.");
        AlertDialog ad = adb.create();
        ad.show();
    }

    public void alertMedia(View view)
    {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Alert 2");
        adb.setMessage("This alert shows a message and some media.\nSimply click out to dismiss this alert.");
        adb.setIcon(R.drawable.ic_launcher_background);
        AlertDialog ad = adb.create();
        ad.show();
    }

    public void alertMediaClose(View view)
    {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Alert 3");
        adb.setMessage("This alert shows a message, some media and a close button\nClick the 'Close Alert' button to dismiss this alert.");
        adb.setIcon(R.drawable.ic_launcher_background);
        adb.setNeutralButton("Close Alert", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        adb.setCancelable(false);
        AlertDialog ad = adb.create();
        ad.show();
    }

    public void changeTwo(View view)
    {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Alert 4");
        adb.setMessage("This alert shows a message and two buttons:\n" +
                "Click the 'Close Alert' button to close this alert.\n" +
                "Click the 'Change Background Color' button to change the color of this background to something random.");
        adb.setPositiveButton("Change Background Color", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                changeBackgroundRandom();
            }
        });
        adb.setNegativeButton("Close Alert", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        adb.setCancelable(false);
        AlertDialog ad = adb.create();
        ad.show();
    }

    public void changeThree(View view)
    {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Alert 5");
        adb.setMessage("This alert shows a message and three buttons:\n" +
                "Click the 'Close Alert' button to close this alert.\n" +
                "Click the 'Change Background Color' button to change the color of this background to a random color.\n" +
                "Click the 'Change Background Color to White' button to change the color of this background to white.");

        adb.setPositiveButton("Change Background Color", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                changeBackgroundRandom();
            }
        });
        adb.setNegativeButton("Close Alert", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        adb.setNeutralButton("Change Background to White", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                llMain.setBackgroundColor(Color.WHITE);
            }
        });
        adb.setCancelable(false);
        AlertDialog ad = adb.create();
        ad.show();
    }

    public void changeBackgroundRandom()
    {
        Random random = new Random();
        int color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        llMain.setBackgroundColor(color);
    }
}