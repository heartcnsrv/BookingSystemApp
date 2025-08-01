package com.example.bookingsystem.user;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.bookingsystem.R;
import com.example.bookingsystem.objectClass.BookingInformation;
import com.example.bookingsystem.objectClass.PaymentInformation;
import com.example.bookingsystem.objectClass.RoomDetailsAndInformation;
import com.example.bookingsystem.objectClass.UserInformation;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.auth.User;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RoomDetails extends AppCompatActivity {

    Button backPage, bookNow;
    FirebaseFirestore firestore;
    DocumentReference referenceBooking, referencePayments;
    String room; //Get room name from recycler view upon clicking
    TextView name, price, location, description;
    ImageView image;
    PaymentInformation payments = new PaymentInformation();
    BookingInformation booking = new BookingInformation();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.user_room_details_page);

        //Initialize id of each item from activity class to variables
        backPage = findViewById(R.id.backButton);
        bookNow = findViewById(R.id.bookNowButton);
        description = findViewById(R.id.roomDetails);
        image = findViewById(R.id.roomImage);
        location = findViewById(R.id.roomLocation);
        name = findViewById(R.id.roomName);
        price = findViewById(R.id.roomPrice);

        firestore = FirebaseFirestore.getInstance();
        room = getIntent().getStringExtra("roomName");

//        Error for the sake of checking if data is being read correctly
        if (room != null) {
            fetchRoomDetailsByName();
        } else {
            Toast.makeText(this, "Room name is missing", Toast.LENGTH_SHORT).show();
        }

        //Goes back to home page when button is clicked
        backPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), HomePage.class));
                finish();
            }
        });

        //Goes to booking details page for user to input booking information
        bookNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                paymentDetails(room);
            }
        });
    }

    //Method will fetch the data from the database related to the room chosen by the user
    private void fetchRoomDetailsByName() {
        firestore.collection("Rooms").whereEqualTo("roomName", room) //Fetch data in the database in the roomName field that has the same room name as the variable room
                .get()
                .addOnSuccessListener(querySnapshot -> {

                    if (!querySnapshot.isEmpty()) { //Will convert the gathered documents in the database into an object class(RoomDetailsAndInformation)
                        RoomDetailsAndInformation roomDetails = querySnapshot.getDocuments()
                                .get(0).toObject(RoomDetailsAndInformation.class);

                        if (roomDetails != null) { //if the room name matches the room details in the data base the details will be displayed
                            displayRoomDetails(roomDetails);
                        }
                    } else {
                        Toast.makeText(this, "Room not found", Toast.LENGTH_SHORT).show(); //Error if room has not been found
                    }
                })
                .addOnFailureListener(e -> {
                    Log.e("Firestore Error", e.getMessage());
                    Toast.makeText(this, "Error fetching room details", Toast.LENGTH_SHORT).show();
                });
    }

    //Displays the details of the room inside the room details page
    private void displayRoomDetails(RoomDetailsAndInformation roomInfo) {
        name.setText(roomInfo.getRoomName());
        description.setText(roomInfo.getRoomDetails());
        location.setText(roomInfo.getRoomLocation());
        price.setText(roomInfo.getRoomPrice());

        Glide.with(this).load(roomInfo.getRoomImage()).into(image);
    }

    //Will let the user set booking details once the book now button has been pressed by the user
    private void paymentDetails(String room) {
        // Create a new dialog
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE); // No title for the dialog window
        dialog.setContentView(R.layout.user_booking_details_page); // Set the custom layout for the dialog

        // Initialize input fields and buttons inside the dialog
        EditText checkInDateButton, checkOutDateButton,checkInTimeButton, checkOutTimeButton, contactInfo, cardNum, exDate, cvv;

        checkInDateButton = dialog.findViewById(R.id.checkInDate);
        checkOutDateButton = dialog.findViewById(R.id.checkOutDate);
        checkInTimeButton = dialog.findViewById(R.id.checkInTime);
        checkOutTimeButton = dialog.findViewById(R.id.checkOutTime);
        contactInfo = dialog.findViewById(R.id.contactNumber);
        cardNum = dialog.findViewById(R.id.cardNumber);
        exDate = dialog.findViewById(R.id.expiryDate);
        cvv = dialog.findViewById(R.id.cvvNum);
        Button confirmButton = dialog.findViewById(R.id.confirmButton);
        TextView price = dialog.findViewById(R.id.roomPrice);

        //sets the price to the price of the selected room
        firestore.collection("Rooms").whereEqualTo("roomName", room) //Fetch data in the database in the roomName field that has the same room name as the variable room
                .get()
                .addOnSuccessListener(querySnapshot -> {

                    if (!querySnapshot.isEmpty()) { //Will convert the gathered documents in the database into an object class(RoomDetailsAndInformation)
                        RoomDetailsAndInformation roomDetails = querySnapshot.getDocuments()
                                .get(0).toObject(RoomDetailsAndInformation.class);

                        if (roomDetails != null) { //if the room name matches the room details in the data base the details will be displayed
                            price.setText(roomDetails.getRoomPrice());
                        }
                    } else {
                        Toast.makeText(this, "Room not found", Toast.LENGTH_SHORT).show(); //Error if room has not been found
                    }
                });

        //A clock pops up where the user can choose their check in time
        checkInTimeButton.setOnClickListener(v -> {
            // Get the current time as the default value
            final Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(RoomDetails.this, android.R.style.Theme_DeviceDefault_Dialog, new TimePickerDialog.OnTimeSetListener() {
                @Override
                public void onTimeSet(TimePicker timePickerDialog, int hourOfDay, int minute) {
                    checkInTimeButton.setText(hourOfDay + ":" + minute);
                }
            }, hour, minute, true);

            timePickerDialog.show();
        });

        //A clock pops up where the user can choose their check out time
        checkOutTimeButton.setOnClickListener(v -> {
            // Get the current time as the default value
            final Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(RoomDetails.this, android.R.style.Theme_DeviceDefault_Dialog, new TimePickerDialog.OnTimeSetListener() {
                @Override
                public void onTimeSet(TimePicker timePickerDialog, int hourOfDay, int minute) {
                    checkOutTimeButton.setText(hourOfDay + ":" + minute);
                }
            }, hour, minute, true);

            timePickerDialog.show();
        });

        //A calendar pops up where the user can choose their check in dates
        checkInDateButton.setOnClickListener(v -> {
            final Calendar calendar = Calendar.getInstance();

            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int date = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(RoomDetails.this, android.R.style.Theme_DeviceDefault_Dialog, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    month = month + 1;
                    checkInDateButton.setText(getMonth(month) + "/" + dayOfMonth + "/" + year);
                }
            }, year, month, date);

            // Set the minimum date to the start of the current year
            Calendar minDate = Calendar.getInstance();
            minDate.set(Calendar.YEAR, year);
            minDate.set(Calendar.MONTH, Calendar.JANUARY);
            minDate.set(Calendar.DAY_OF_MONTH, 1);

            // Set the maximum date to two years from now
            Calendar maxDate = Calendar.getInstance();
            maxDate.add(Calendar.YEAR, 2);

            datePickerDialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
            datePickerDialog.getDatePicker().setMaxDate(maxDate.getTimeInMillis());

            datePickerDialog.show();
        });

        //Calendar pop up where the user can choose when they can check out
        checkOutDateButton.setOnClickListener(v -> {
            final Calendar calendar = Calendar.getInstance();

            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int date = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(RoomDetails.this, android.R.style.Theme_DeviceDefault_Dialog, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    month = month + 1;
                    checkOutDateButton.setText(getMonth(month) + "/" + dayOfMonth + "/" + year);
                }
            }, year, month, date);

            // Set the minimum date to the start of the current year
            Calendar minDate = Calendar.getInstance();
            minDate.set(Calendar.YEAR, year);
            minDate.set(Calendar.MONTH, Calendar.JANUARY);
            minDate.set(Calendar.DAY_OF_MONTH, 1);

            // Set the maximum date to two years from now
            Calendar maxDate = Calendar.getInstance();
            maxDate.add(Calendar.YEAR, 2);

            datePickerDialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
            datePickerDialog.getDatePicker().setMaxDate(maxDate.getTimeInMillis());

            datePickerDialog.show();
        });

        // Handle the Confirm Payment button
        confirmButton.setOnClickListener(v -> {
            // Collect all input data and perform validation if necessary
            String contactNumber, cardNumber, expiryDate, cvvNum, checkIn, checkOut, checkInTime, checkOutTime;

            contactNumber = contactInfo.getText().toString();
            cardNumber = cardNum.getText().toString();
            expiryDate = exDate.getText().toString();
            cvvNum = cvv.getText().toString();
            checkIn = checkInDateButton.getText().toString();
            checkOut = checkOutDateButton.getText().toString();
            checkInTime = checkInTimeButton.getText().toString();
            checkOutTime = checkOutTimeButton.getText().toString();

            /* Validates user input
             * Continues to payment confirmed page if all user input is validated
             * Books the user in when all validations are passed
             */
            if (TextUtils.isEmpty(checkInTime)) {
                checkInTimeButton.setError("Check out time cannot be Empty");
                checkInTimeButton.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(checkOutTime)) {
                checkOutTimeButton.setError("Check In time cannot be Empty");
                checkOutTimeButton.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(checkOut)) {
                checkOutDateButton.setError("Check out date cannot be Empty");
                checkOutDateButton.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(checkIn)) {
                checkInDateButton.setError("Check In date cannot be Empty");
                checkInDateButton.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(contactNumber)) {
                contactInfo.setError("Birthdate cannot be Empty");
                contactInfo.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(cardNumber)) {
                cardNum.setError("First name cannot be Empty");
                cardNum.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(expiryDate)) {
                exDate.setError("Last name cannot be Empty");
                exDate.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(cvvNum)) {
                cvv.setError("Email cannot be Empty");
                cvv.requestFocus();
                return;
            }

            if (cardNumber.length() != 16) {
                cardNum.setError("Card Number should not be less than or greater than 16");
                cardNum.requestFocus();
                return;
            }

            if (cvvNum.length() != 3) {
                cvv.setError("CVV should not be less than or greater than 3");
                cvv.requestFocus();
                return;
            }

            else {
                //Stores booking information
                Map<String, Object> infoBooking = new HashMap<>();

                //Stores payment information
                Map<String, Object> infoPayment = new HashMap<>();

                FirebaseAuth mAuth = FirebaseAuth.getInstance();
                FirebaseUser userAuth = mAuth.getCurrentUser();

                //Retrieves the name of the user from the database to be saved in the bookings database
                firestore.collection("Users").whereEqualTo("email", Objects.requireNonNull(userAuth).getEmail())
                        .get()
                        .addOnSuccessListener(querySnapshot -> {

                            if (!querySnapshot.isEmpty()) { //Will convert the gathered documents in the database into an object class
                                UserInformation user = querySnapshot.getDocuments()
                                        .get(0).toObject(UserInformation.class);

                                if (user != null) {
                                    //Sets the information for object class payment details
                                    payments.setCardNumber(cardNumber);
                                    payments.setCvv(cvvNum);
                                    payments.setExpiryDate(expiryDate);
                                    payments.setNameOnCard(user.getName());

                                    String nameOnCard = payments.getNameOnCard();

                                    infoPayment.put("cardNumber", cardNumber);
                                    infoPayment.put("cvv", cvvNum);
                                    infoPayment.put("expiryDate", expiryDate);
                                    infoPayment.put("nameOnCard", nameOnCard);

                                    referencePayments = firestore.collection("Payments").document(Objects.requireNonNull(userAuth.getEmail()));

                                    referencePayments.set(infoPayment);

                                    //Sets the information for object class
                                    booking.setContactNumber(contactNumber);
                                    booking.setCheckInDate(checkIn);
                                    booking.setCheckOutDate(checkOut);
                                    booking.setCheckInTime(checkInTime);
                                    booking.setCheckOutTime(checkOutTime);
                                    booking.setEmail(userAuth.getEmail());
                                    booking.setName(user.getName());

                                    String fullName = booking.getName();

                                    //Places booking data inside the database
                                    infoBooking.put("checkInDate", checkIn);
                                    infoBooking.put("checkOutDate", checkOut);
                                    infoBooking.put("email", userAuth.getEmail());
                                    infoBooking.put("contactNumber", contactNumber);
                                    infoBooking.put("checkInTime", checkInTime);
                                    infoBooking.put("checkOutTime", checkOutTime);
                                    infoBooking.put("roomName", room);
                                    infoBooking.put("name", fullName);

                                    Intent intent = new Intent(getApplicationContext(), PaymentDetails.class);

                                    //sets the price to the price of the selected room
                                    firestore.collection("Rooms").whereEqualTo("roomName", room) //Fetch data in the database in the roomName field that has the same room name as the variable room
                                            .get()
                                            .addOnSuccessListener(Snapshot -> {

                                                if (!Snapshot.isEmpty()) { //Will convert the gathered documents in the database into an object class(RoomDetailsAndInformation)
                                                    RoomDetailsAndInformation roomDetails = Snapshot.getDocuments()
                                                            .get(0).toObject(RoomDetailsAndInformation.class);

                                                    if (roomDetails != null) { //if the room name matches the room details in the data base the details will be displayed
                                                        intent.putExtra("roomDetails", roomDetails.getRoomDetails());
                                                        intent.putExtra("roomPrice", roomDetails.getRoomPrice());
                                                        intent.putExtra("roomImage", roomDetails.getRoomImage()); // URL for the room image
                                                    }
                                                } else {
                                                    Toast.makeText(this, "Room not found", Toast.LENGTH_SHORT).show(); //Error if room has not been found
                                                }
                                            });

                                    // Pass data to PaymentDetails
                                    intent.putExtra("roomName", room);
                                    intent.putExtra("checkInDate", checkIn);
                                    intent.putExtra("checkOutDate", checkOut);
                                    intent.putExtra("name", fullName);
                                    intent.putExtra("email", userAuth.getEmail());
                                    intent.putExtra("contactNumber", contactNumber);
                                    intent.putExtra("cardNumber", cardNumber);
                                    intent.putExtra("expiryDate", expiryDate);
                                    intent.putExtra("cvv", cvvNum);
                                    intent.putExtra("nameOnCard", fullName);


                                    referenceBooking = firestore.collection("Bookings").document(userAuth.getEmail());

                                    referenceBooking.set(infoBooking).addOnSuccessListener(view -> { //goes to booking successful page if data saving to database is successful
                                        startActivity(intent);
                                        finish();
                                    });
                                }
                            } else {
                                Toast.makeText(this, "Error Booking", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });

        // Show the dialog
        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimation;
        dialog.getWindow().setGravity(Gravity.BOTTOM);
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
