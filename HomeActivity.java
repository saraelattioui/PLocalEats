
/*
 * Projet : LocalEats
 * Fichier : HomeActivity.java
 * Description : Affichage et détails des restaurants
 * Responsable(s) : Sara Elattioui
 */

package com.localeats.app;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    ListView listRestaurants;
    ArrayList<String> restaurants;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Récupération de l'email
        String userEmail = getIntent().getStringExtra("USER_EMAIL");

        Toast.makeText(this,
                "Bienvenue " + userEmail,
                Toast.LENGTH_LONG).show();

        // Initialisation de la liste
        listRestaurants = findViewById(R.id.listRestaurants);

        restaurants = new ArrayList<>();

        restaurants.add("Burger House");
        restaurants.add("Pizza Time");
        restaurants.add("Sushi World");
        restaurants.add("Tacos Express");
        restaurants.add("Chicken Spot");

        // Adaptateur pour afficher les restaurants
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                restaurants
        );

        listRestaurants.setAdapter(adapter);

        // Affichage des détails après sélection
        listRestaurants.setOnItemClickListener((parent, view, position, id) -> {

            String restaurant = restaurants.get(position);
            String information = "";

            switch (position) {
                case 0:
                    information = "Cuisine : Américaine\n"
                            + "Spécialité : Burgers\n"
                            + "Prix moyen : 50 DH";
                    break;

                case 1:
                    information = "Cuisine : Italienne\n"
                            + "Spécialité : Pizzas\n"
                            + "Prix moyen : 65 DH";
                    break;

                case 2:
                    information = "Cuisine : Japonaise\n"
                            + "Spécialité : Sushi\n"
                            + "Prix moyen : 80 DH";
                    break;

                case 3:
                    information = "Cuisine : Fast-food\n"
                            + "Spécialité : Tacos\n"
                            + "Prix moyen : 40 DH";
                    break;

                case 4:
                    information = "Cuisine : Fast-food\n"
                            + "Spécialité : Poulet\n"
                            + "Prix moyen : 55 DH";
                    break;
            }

            new AlertDialog.Builder(HomeActivity.this)
                    .setTitle(restaurant)
                    .setMessage(information)
                    .setPositiveButton("Fermer", null)
                    .show();
        });
    }
}
