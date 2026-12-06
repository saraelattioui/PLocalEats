
package com.localeats.app;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText searchBar;
    TextView restaurantBurger, restaurantPizza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchBar = findViewById(R.id.searchBar);
        restaurantBurger = findViewById(R.id.restaurantBurger);
        restaurantPizza = findViewById(R.id.restaurantPizza);

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

                String recherche = s.toString().toLowerCase().trim();

                restaurantBurger.setVisibility(
                        "burger".contains(recherche)
                                || "burger house".contains(recherche)
                                ? android.view.View.VISIBLE
                                : android.view.View.GONE
                );

                restaurantPizza.setVisibility(
                        "pizza".contains(recherche)
                                || "pizza time".contains(recherche)
                                ? android.view.View.VISIBLE
                                : android.view.View.GONE
                );
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }
}
