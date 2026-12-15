package com.panlasigui.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    private String summary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        String fullName = getIntent().getStringExtra("FULL_NAME");
        String address = getIntent().getStringExtra("ADDRESS");
        String email = getIntent().getStringExtra("EMAIL");
        String contact = getIntent().getStringExtra("CONTACT");

        if (fullName == null) fullName = "User";
        if (address == null) address = "";
        if (email == null) email = "";
        if (contact == null) contact = "";

        ((TextView) findViewById(R.id.tvRegistrationName)).setText(fullName);
        summary = "Registration Summary\n" +
                "Name: " + fullName + "\n" +
                "Address: " + address + "\n" +
                "Email: " + email + "\n" +
                "Contact No.: " + contact;
        ((TextView) findViewById(R.id.tvRegistrationSummary)).setText(summary);



        Button btnHome = findViewById(R.id.btnHome);
        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(ConfirmationActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
