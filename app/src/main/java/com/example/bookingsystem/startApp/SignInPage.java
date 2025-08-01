package com.example.bookingsystem.startApp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bookingsystem.R;
import com.example.bookingsystem.admin.AdminHomePage;
import com.example.bookingsystem.user.HomePage;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Objects;

public class SignInPage extends AppCompatActivity {
    //Global variables
    FirebaseAuth mAuth;
    EditText emailInput, passwordInput;
    Button signInButton;
    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.sign_in_ui);

        //Instances for firebase database
        mAuth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();

        //Implementing the function id to variables to be used in the program
        signInButton = findViewById(R.id.signInButton);
        emailInput = findViewById(R.id.editTextEmailAddress);
        passwordInput = findViewById(R.id.editTextPassword);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Opens the sign up page when the link is pressed by the user
        TextView signUp= findViewById(R.id.signUpLink);
        signUp.setOnClickListener(view -> {
            Intent signUpPage = new Intent(SignInPage.this, SignUpPage.class); //sets the page that will be opened upon clicking
            startActivity(signUpPage); //opens page once text is pressed by the user
        });

        //Opens forgot password and email page when the link is pressed by the user
        TextView forgotPassEmail = findViewById(R.id.forgotPassEmailLink);
        forgotPassEmail.setOnClickListener(view -> {
            Intent forgot = new Intent(getApplicationContext(), ForgotPassEmail.class); //sets the page that will be opened upon clicking
            startActivity(forgot); //opens page once text is pressed by the user
        });

        //Sets the action for the sign in button when the button is pressed by the user
        signInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Gets the string value of the user input in the input text box
                String email, password;
                email = String.valueOf(emailInput.getText());
                password = String.valueOf(passwordInput.getText());

                //Checks and validates whether the requirements are empty or not
                if (TextUtils.isEmpty(email)) {
                    emailInput.setError("Email cannot be empty");
                    emailInput.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    passwordInput.setError("Password cannot be empty");
                    passwordInput.requestFocus();
                    return;
                }

                //Authentication for password and email of the user
                mAuth.signInWithEmailAndPassword(email, password).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                    @Override
                    public void onSuccess(AuthResult authResult) {
                        Toast.makeText(SignInPage.this, "Logged in Successfully", Toast.LENGTH_SHORT).show(); //pop up message will show if the user has successfully logged in

                        checkUserAccessLevel(Objects.requireNonNull(authResult.getUser()).getEmail()); //method to check if the user trying to log in is an admin or not
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(SignInPage.this, e.getMessage(), Toast.LENGTH_SHORT).show(); //pop up message if there's an error in the log in process of the user
                    }
                });
            }
        });
    }

    /**
     * Checks whether the user is an admin or not
     * Redirects the user to admin home page if the user is an admin else user home page if not
     * @param email is the user's information to check if the user has a field of admin or user in the database
     */
    private void checkUserAccessLevel(String email) {
        DocumentReference reference = firestore.collection("Users").document(email); //opens the database, collects user information of the user who logged in

        //uses gathered data from the database to validate whether the user is an admin or not
        reference.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                Log.d("TAG", "onSuccess: " + documentSnapshot.getData());

                //Check user access level
                if(documentSnapshot.getString("admin") != null) { //If user is an admin redirect to user home page
                    startActivity(new Intent(SignInPage.this, AdminHomePage.class)); //goes to admin home page
                    finish(); //does not let the user go back to log in page
                }

                else { //If the user is not an admin redirect to user home page
                    startActivity(new Intent(SignInPage.this, HomePage.class)); //goes to user home page
                    finish(); //does not let the user go back to log in page
                }
            }
        });
    }
}