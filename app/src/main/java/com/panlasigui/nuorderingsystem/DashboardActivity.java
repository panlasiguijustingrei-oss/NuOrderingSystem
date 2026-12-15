package com.panlasigui.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private RadioGroup foodGroup;
    private Button btnViewOrder;

    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);


        tvWelcome = findViewById(R.id.tvWelcome);
        foodGroup = findViewById(R.id.foodGroup);
        btnViewOrder = findViewById(R.id.btnViewOrder);


        username = getIntent().getStringExtra("USERNAME");

        if (username == null || username.trim().isEmpty()) {
            username = "student";
        }

        // Display welcome message
        tvWelcome.setText("Welcome, " + username + "!");

        // View Order button
        btnViewOrder.setOnClickListener(v -> {

            int selectedFood = foodGroup.getCheckedRadioButtonId();

            if (selectedFood == -1) {
                Toast.makeText(
                        DashboardActivity.this,
                        "Please choose your food!",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            String food;
            double price;

            if (selectedFood == R.id.rbBurger) {
                food = "Burger";
                price = 65.00;

            } else if (selectedFood == R.id.rbFries) {
                food = "Fries";
                price = 45.00;

            } else {
                food = "Iced Tea";
                price = 35.00;
            }

            Intent intent = new Intent(
                    DashboardActivity.this,
                    OrderSummaryActivity.class
            );

            intent.putExtra("USERNAME", username);
            intent.putExtra("FOOD", food);
            intent.putExtra("PRICE", price);

            startActivity(intent);
        });
    }
}