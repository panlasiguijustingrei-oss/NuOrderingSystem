package com.panlasigui.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private String fullName, address, email, contact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        fullName = getIntent().getStringExtra("FULL_NAME");
        address = getIntent().getStringExtra("ADDRESS");
        email = getIntent().getStringExtra("EMAIL");
        contact = getIntent().getStringExtra("CONTACT");

        ((TextView) findViewById(R.id.tvProfileName)).setText(valueOrEmpty(fullName));
        ((TextView) findViewById(R.id.tvProfileAddress)).setText(valueOrEmpty(address));
        ((TextView) findViewById(R.id.tvProfileEmail)).setText(valueOrEmpty(email));
        ((TextView) findViewById(R.id.tvProfileContact)).setText(valueOrEmpty(contact));

        Button btnConfirm = findViewById(R.id.btnConfirmProfile);
        btnConfirm.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, ConfirmationActivity.class);
            intent.putExtra("FULL_NAME", fullName);
            intent.putExtra("ADDRESS", address);
            intent.putExtra("EMAIL", email);
            intent.putExtra("CONTACT", contact);
            startActivity(intent);
        });
    }

    private String valueOrEmpty(String value) {
        return value == null ? "" : value;
    }
}
