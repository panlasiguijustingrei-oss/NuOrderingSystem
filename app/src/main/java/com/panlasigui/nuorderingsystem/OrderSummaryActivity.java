
package com.panlasigui.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class OrderSummaryActivity extends AppCompatActivity {

    private TextView tvCustomer;
    private TextView tvFood;
    private TextView tvPrice;
    private Button btnShareOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summarry);

        tvCustomer = findViewById(R.id.tvCustomer);
        tvFood = findViewById(R.id.tvFood);
        tvPrice = findViewById(R.id.tvPrice);
        btnShareOrder = findViewById(R.id.btnShareOrder);

        String username = getIntent().getStringExtra("USERNAME");
        String food = getIntent().getStringExtra("FOOD");
        double price = getIntent().getDoubleExtra("PRICE", 0.00);

        if (username == null) {
            username = "student";
        }

        if (food == null) {
            food = "No food selected";
        }

        tvCustomer.setText("Customer: " + username);
        tvFood.setText("Food: " + food);

        tvPrice.setText(String.format(
                Locale.getDefault(),
                "Price: ₱%.2f",
                price
        ));

        final String finalUsername = username;
        final String finalFood = food;

        btnShareOrder.setOnClickListener(v -> {

            String orderDetails =
                    "NU Ordering System\n\n" +
                            "Order Summary\n" +
                            "Food: " + finalFood + "\n" +
                            String.format(
                                    Locale.getDefault(),
                                    "Price: ₱%.2f\n",
                                    price
                            ) +
                            "Customer: " + finalUsername;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    orderDetails
            );

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share your order"
            ));
        });
    }
}
