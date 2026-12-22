package com.example.ex0921;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private LinearLayout llMain;
    private AlertDialog[] alerts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        llMain = findViewById(R.id.llMain);
        alerts = new AlertDialog[]{null, null, null, null, null};
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        getMenuInflater().inflate(R.menu.main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        int id = item.getItemId();

        if(id == R.id.miCredits)
        {
            Intent si = new Intent(this, CreditsActivity.class);
            startActivity(si);
        }

        return super.onOptionsItemSelected(item);
    }

    public void displayAlert(View view)
    {
        if(alerts[0] == null)
        {
            AlertDialog.Builder adb = new AlertDialog.Builder(this);
            adb.setTitle("Alert 1");
            adb.setMessage("This alert only shows a message.\nSimply click out to dismiss this alert.");
            alerts[0] = adb.create();
        }
        alerts[0].show();
    }

    public void displayAlertMedia(View view)
    {
        if(alerts[1] == null)
        {
            AlertDialog.Builder adb = new AlertDialog.Builder(this);
            adb.setTitle("Alert 2");
            adb.setMessage("This alert shows a message and some media.\nSimply click out to dismiss this alert.");
            adb.setIcon(R.drawable.ic_launcher_background);
            alerts[1] = adb.create();
        }
        alerts[1].show();
    }

    public void displayAlertMediaClose(View view)
    {
        if(alerts[2] == null)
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
            alerts[2] = adb.create();
        }
        alerts[2].show();
    }

    public void displayChangeTwo(View view)
    {
        if(alerts[3] == null)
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
            alerts[3] = adb.create();
        }
        alerts[3].show();
    }

    public void displayChangeThree(View view)
    {
        if(alerts[4] == null)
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
            alerts[4] = adb.create();
        }
        alerts[4].show();
    }

    public void changeBackgroundRandom()
    {
        Random random = new Random();
        int color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        llMain.setBackgroundColor(color);
    }
}