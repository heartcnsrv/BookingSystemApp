package com.example.bookingsystem.startApp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;

public class ProvideEmail extends AppCompatActivity {

    EditText provideEmail;
    Button resetPassword;
    FirebaseAuth mAuth;
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.provide_email_password_change);

        /** Goes back to sign in page when button is toggled */
        Button back = findViewById(R.id.backButton2);
        back.setOnClickListener(view -> {
            Intent backPage = new Intent(ProvideEmail.this, SignInPage.class); //sets the page to be opened when link is clicked
            startActivity(backPage); //opens page when the user presses the link
        });

        provideEmail = findViewById(R.id.confirmEmailExists);
        resetPassword = findViewById(R.id.resetPassword);

        mAuth = FirebaseAuth.getInstance();

        resetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                email = String.valueOf(provideEmail.getText()).trim();

                if (!TextUtils.isEmpty(email)) {
                    passwordReset();
                } else {
                    provideEmail.setError("Email field can't be empty");
                }
            }
        });
    }

    private void passwordReset() {
        mAuth.sendPasswordResetEmail(email).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Toast.makeText(ProvideEmail.this, "Reset password link has been sent to your email", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(ProvideEmail.this, SignInPage.class);
                startActivity(intent);
                finish();
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(ProvideEmail.this, "Email does not exist", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
