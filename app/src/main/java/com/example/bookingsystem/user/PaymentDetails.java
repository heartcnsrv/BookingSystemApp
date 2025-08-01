package com.example.bookingsystem.user;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.bookingsystem.R;
import com.google.firebase.firestore.FirebaseFirestore;

public class PaymentDetails extends AppCompatActivity {

    TextView cvv, cardNumber, expiryDate, nameOnCard, roomName, roomDetails, roomPrice, checkInDate, checkOutDate, name, contactNumber, email;
    Button confirmation, backPage;
    ImageView roomImage;
    FirebaseFirestore firestore;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.user_payment_confirmation_page);

        cvv = findViewById(R.id.cvvNum);
        cardNumber = findViewById(R.id.cardNumber);
        expiryDate = findViewById(R.id.expiryDate);
        nameOnCard = findViewById(R.id.nameOnCard);
        roomName = findViewById(R.id.roomName);
        roomDetails = findViewById(R.id.roomDetails);
        roomPrice = findViewById(R.id.roomPrice);
        checkInDate = findViewById(R.id.checkInDate);
        checkOutDate = findViewById(R.id.checkOutDate);
        name = findViewById(R.id.name);
        contactNumber = findViewById(R.id.contactNumber);
        email = findViewById(R.id.email);
        roomImage = findViewById(R.id.roomImage);

        Bundle extras = getIntent().getExtras();

        if (extras != null) {
            roomName.setText(extras.getString("roomName"));
            roomDetails.setText(extras.getString("roomDetails"));
            roomPrice.setText(extras.getString("roomPrice"));
            checkInDate.setText(extras.getString("checkInDate"));
            checkOutDate.setText(extras.getString("checkOutDate"));
            name.setText(extras.getString("name"));
            email.setText(extras.getString("email"));
            contactNumber.setText(extras.getString("contactNumber"));
            cardNumber.setText(extras.getString("cardNumber"));
            expiryDate.setText(extras.getString("expiryDate"));
            cvv.setText(extras.getString("cvv"));
            nameOnCard.setText(extras.getString("nameOnCard"));

            String imageUrl = extras.getString("roomImage");

            if (imageUrl != null) {
                Glide.with(this).load(imageUrl).into(roomImage);
            }
        }

        backPage = findViewById(R.id.backButton);
        confirmation = findViewById(R.id.confirmButton);

        confirmation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PaymentDetails.this, BookingSuccessful.class);

                intent.putExtra("roomName", roomName.getText().toString());
                intent.putExtra("roomPrice", roomPrice.getText().toString());
                intent.putExtra("checkInDate", checkInDate.getText().toString());
                intent.putExtra("checkOutDate", checkOutDate.getText().toString());
                intent.putExtra("name", name.getText().toString());
                intent.putExtra("email", email.getText().toString());
                intent.putExtra("contactNumber", contactNumber.getText().toString());

                startActivity(intent);
                finish();
            }
        });

        backPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(PaymentDetails.this, RoomDetails.class));
                finish();
            }
        });
    }
}
