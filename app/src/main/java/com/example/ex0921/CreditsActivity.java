package com.example.ex0921;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Activity for displaying credits.
 *
 * @author Lavi Vainer
 * @since 22/12/2026
 * @version 1.0
 */
public class CreditsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_credits);
    }

    /**
     * Displays the main.xml file options menu in the res/menu folder.
     * @param menu  The menu to display in.
     * @return      True if the process of initializing the menu with the options in the aforementioned file was successful, false otherwise
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        getMenuInflater().inflate(R.menu.main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    /**
     * Finishes the intent if the user wants to go back to MainActivity
     * @param item  The MenuItem selected in the options menu.
     * @return      True if the MenuItem was handled, false otherwise
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        int id = item.getItemId();

        if(id == R.id.miMain)
        {
            finish();
        }

        return super.onOptionsItemSelected(item);
    }
}