package com.example.bookingsystem.startApp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.example.bookingsystem.objectClass.UserInformation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class SignUpPage extends AppCompatActivity {

    EditText emailInput, passwordInput, firstNameInput, lastNameInput, dateOfBirth;
    Button signUpButton;
    FirebaseAuth mAuth;
    private int month, date, year;
    RadioGroup radioGroup;
    RadioButton male, female, others;
    UserInformation userInfo;
    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.sign_up_ui);
        mAuth = FirebaseAuth.getInstance();

        //Redirects back to sign in page when button is pressed by the user
        Button back = findViewById(R.id.backButton1);
        back.setOnClickListener(view -> {
            Intent backPage = new Intent(SignUpPage.this, SignInPage.class); //Current page to Sign in page
            startActivity(backPage);
        });

        //Redirects user back to sign in page when the user pressed already a user link
        TextView logInLink = findViewById(R.id.logInLink);
        logInLink.setOnClickListener(view -> {
            Intent signIpPage = new Intent(SignUpPage.this, SignInPage.class); //Current page to Sign in page
            startActivity(signIpPage);
        });

        //Declare id to variables
        emailInput = findViewById(R.id.inputEmailAddress);
        passwordInput = findViewById(R.id.inputPassword);
        firstNameInput = findViewById(R.id.inputFirstName);
        lastNameInput = findViewById(R.id.inputLastName);
        signUpButton = findViewById(R.id.signUpButton);
        dateOfBirth = findViewById(R.id.datePicker);
        radioGroup = findViewById(R.id.genderPick);
        male = findViewById(R.id.maleSelect);
        female = findViewById(R.id.femaleSelect);
        others = findViewById(R.id.othersSelect);


        /* Calendar pops up when user clicks on button
         * Creates a calendar pop up
         * Makes user select date, month, and year
         */
        dateOfBirth.setOnClickListener(new View.OnClickListener() {
            final Calendar calendar = Calendar.getInstance();

            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int date = calendar.get(Calendar.DAY_OF_MONTH);

            @Override
            public void onClick(View v) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(SignUpPage.this, android.R.style.Theme_DeviceDefault_Dialog, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        month = month + 1;
                        dateOfBirth.setText(getMonth(month) + "/" + dayOfMonth + "/" + year);
                    }
                }, year, month, date);

                // Set the minimum date to the start of the current year
                Calendar minDate = Calendar.getInstance();
                minDate.set(Calendar.YEAR, 1800);
                minDate.set(Calendar.MONTH, Calendar.JANUARY);
                minDate.set(Calendar.DAY_OF_MONTH, 1);

                // Set the maximum date to two years from now
                Calendar maxDate = Calendar.getInstance();
                maxDate.add(Calendar.YEAR, year);

                datePickerDialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
                datePickerDialog.getDatePicker().setMaxDate(maxDate.getTimeInMillis());

                datePickerDialog.show();
            }
        });

        userInfo = new UserInformation();
        firestore = FirebaseFirestore.getInstance();

        //Register's user information inside the database and creates an account for the user
        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //Gets the string value of user input
                String name, email, password, firstName, lastName, birthdate, maleGender, femaleGender, othersGender, gender = "";
                email = String.valueOf(emailInput.getText());
                password = String.valueOf(passwordInput.getText());
                firstName = String.valueOf(firstNameInput.getText());
                lastName = String.valueOf(lastNameInput.getText());
                birthdate = String.valueOf(dateOfBirth.getText());
                maleGender = String.valueOf(male.getText());
                femaleGender = String.valueOf(female.getText());
                othersGender = String.valueOf(others.getText());
                name = firstName + " " + lastName;

                /* Validates user input
                 * Continues to log in page if all user input is validated
                 * Creates account if all information is validated
                 */
                if (TextUtils.isEmpty(birthdate)) {
                    dateOfBirth.setError("Birthdate cannot be Empty");
                    dateOfBirth.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(firstName)) {
                    firstNameInput.setError("First name cannot be Empty");
                    firstNameInput.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(lastName)) {
                    lastNameInput.setError("Last name cannot be Empty");
                    lastNameInput.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(email)) {
                    emailInput.setError("Email cannot be Empty");
                    emailInput.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    passwordInput.setError("Password cannot be Empty");
                    passwordInput.requestFocus();
                    return;
                }

                if (password.length() < 8) {
                    passwordInput.setError("Password should be a minimum of 8 characters");
                    passwordInput.requestFocus();
                    return;
                }

                if (!male.isChecked() && !female.isChecked() && !others.isChecked()) {
                    others.setError("Select Gender");
                    others.requestFocus();
                }

                else {

                    /*
                     * Sets the values for user information
                     * Saves information inside database
                     */
                    Map<String, Object> info = new HashMap<>();

                    userInfo.setName(name);
                    userInfo.setFirstName(firstName);
                    userInfo.setLastName(lastName);
                    userInfo.setBirthdate(birthdate);
                    userInfo.setEmail(email);

                    if (male.isChecked()) {
                        gender = maleGender;
                        userInfo.setGender(gender);
                        info.put("gender", gender);

                    } else if (female.isChecked()) {
                        gender = femaleGender;
                        userInfo.setGender(gender);
                        info.put("gender", gender);

                    } else if (others.isChecked()) {
                        gender = othersGender;
                        userInfo.setGender(gender);
                        info.put("gender", gender);
                    }

                    mAuth.createUserWithEmailAndPassword(email, password).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                        @Override
                        public void onSuccess(AuthResult authResult) {
                            FirebaseUser user = mAuth.getCurrentUser();
                            DocumentReference reference = firestore.collection("Users").document(Objects.requireNonNull(user.getEmail()));

                            //Sets the information to be placed inside the database
                            info.put("name", name);
                            info.put("firstName", firstName);
                            info.put("lastName", lastName);
                            info.put("birthdate", birthdate);
                            info.put("email", email);

                            //Sets a field if the user is an admin or not
                            info.put("user", "0"); //Access Level is 0 if the user is not an admin else the user is an admin

                            reference.set(info); //Places all information of the user inside the database

                            Toast.makeText(SignUpPage.this, "Account Successfully Created", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(SignUpPage.this, SignInPage.class));
                            finish();
                        }
                    }).addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Toast.makeText(SignUpPage.this, "Account Already Exists " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }

    /**
     * Converts the int value of months to string
     * @return  the string value of each month
     * @param month int value of each month
     */
    private String getMonth(int month) {
        if (month == 1)
            return "JAN";

        if (month == 2)
            return "FEB";

        if (month == 3)
            return "MAR";

        if (month == 4)
            return "APR";

        if (month == 5)
            return "MAY";

        if (month == 6)
            return "JUN";

        if (month == 7)
            return "JUL";

        if (month == 8)
            return "AUG";

        if (month == 9)
            return "SEP";

        if (month == 10)
            return "OCT";

        if (month == 11)
            return "NOV";

        if (month == 12)
            return "DEC";

        //Default
        return "JAN";
    }
}
