package com.example.bookingsystem.startApp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;

public class ForgotPassEmail extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.forgot_password_email);

        /** Goes back to sign in page when button is toggled */
        Button back = findViewById(R.id.backButton1);
        back.setOnClickListener(view -> {
            Intent backPage = new Intent(ForgotPassEmail.this, SignInPage.class); //sets the page to be opened when link is clicked
            startActivity(backPage); //opens page when the user presses the link
        });

        Button forgotEmail = findViewById(R.id.forgotEmail);
        forgotEmail.setOnClickListener(view -> {
            Intent changeEmailPage = new Intent(ForgotPassEmail.this, ChangeEmailAddress.class);
            startActivity(changeEmailPage);
        });

        Button forgotPassword = findViewById(R.id.forgotPassword);
        forgotPassword.setOnClickListener(view -> {
            Intent provideEmailPage = new Intent(ForgotPassEmail.this, ProvideEmail.class);
            startActivity(provideEmailPage);
        });
    }
}
