package com.example.bookingsystem.startApp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;

public class ChangePassword extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.change_password_ui);

        /** Goes back to sign in page when button is toggled */
        Button back = findViewById(R.id.backButton2);
        back.setOnClickListener(view -> {
            Intent backPage = new Intent(ChangePassword.this, ForgotPassEmail.class); //sets the page to be opened when link is clicked
            startActivity(backPage); //opens page when the user presses the link
        });
    }
}
