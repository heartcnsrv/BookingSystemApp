package com.example.bookingsystem.user;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;

public class BookingSuccessful extends AppCompatActivity {

    TextView roomName, roomPrice, checkInDate, checkOutDate, name, email, contactNumber;
    Button doneButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.user_booking_successful_page);

        roomName = findViewById(R.id.roomName);
        roomPrice = findViewById(R.id.roomPrice);
        checkInDate = findViewById(R.id.checkInDate);
        checkOutDate = findViewById(R.id.checkOutDate);
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        contactNumber = findViewById(R.id.contactNumber);

        Bundle extras = getIntent().getExtras();

        if (extras != null) {
            roomName.setText(extras.getString("roomName"));
            roomPrice.setText(extras.getString("roomPrice"));
            checkInDate.setText(extras.getString("checkInDate"));
            checkOutDate.setText(extras.getString("checkOutDate"));
            name.setText(extras.getString("name"));
            email.setText(extras.getString("email"));
            contactNumber.setText(extras.getString("contactNumber"));
        }

        doneButton = findViewById(R.id.doneButton);

        doneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(BookingSuccessful.this, HomePage.class));
                finish();
            }
        });
    }
}
