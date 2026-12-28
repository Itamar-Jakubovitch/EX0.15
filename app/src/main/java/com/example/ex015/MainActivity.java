package com.example.ex015;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Activity with an Options Menu for arithmetic operations and layout color changes.
 */
public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2;
    TextView tvResult;
    LinearLayout mainLayout;

    /**
     * Initializes the views and layout references.
     *
     * @param savedInstanceState saved activity state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);
        mainLayout = findViewById(R.id.mainLayout);
    }

    /**
     * Inflates the options menu items.
     *
     * @param menu options menu
     * @return true if displayed
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "+");
        menu.add(0, 2, 1, "-");
        menu.add(0, 3, 2, "*");
        menu.add(0, 4, 3, "/");
        menu.add(0, 5, 4, "Red");
        menu.add(0, 6, 5, "Blue");
        menu.add(0, 7, 6, "Reset");
        return true;
    }
}