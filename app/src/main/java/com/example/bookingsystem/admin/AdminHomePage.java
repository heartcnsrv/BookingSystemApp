package com.example.bookingsystem.admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class AdminHomePage extends AppCompatActivity {

    Button add, delete;

    //DUMMY VARIABLES
    TextView validation1, validation2, validation3, validation4, validation5, validation6, validation7;
    EditText searchBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.admin_home_page);

        //Implement id functions to variables
        add = findViewById(R.id.addRoom);
        delete = findViewById(R.id.deleteRoom);

        //DUMMY CONTAINER IDS
        validation1 = findViewById(R.id.roomValidation1);
        validation2 = findViewById(R.id.roomValidation2);
        validation3 = findViewById(R.id.roomValidation3);
        validation4 = findViewById(R.id.roomValidation4);
        validation5 = findViewById(R.id.roomValidation5);
        validation6 = findViewById(R.id.roomValidation6);
        validation7 = findViewById(R.id.roomValidation7);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, AddRoomPage.class));
                finish();
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, DeleteRoomPage.class));
                finish();
            }
        });

        //FOR DUMMY PRESENTATION ONLY NO DATABASE YET
        validation1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, AdminBookingDetailsPage.class));
                finish();
            }
        });

        validation2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, AdminBookingDetailsPage.class));
                finish();
            }
        });

        validation3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, AdminBookingDetailsPage.class));
                finish();
            }
        });

        validation4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, AdminBookingDetailsPage.class));
                finish();
            }
        });

        validation5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, AdminBookingDetailsPage.class));
                finish();
            }
        });

        validation6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, AdminBookingDetailsPage.class));
                finish();
            }
        });

        validation7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminHomePage.this, AdminBookingDetailsPage.class));
                finish();
            }
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.admin_bottom_navigation);

        // Set the default selected item
        bottomNavigationView.setSelectedItemId(R.id.homeAdmin);

        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    int id = item.getItemId();

                    if (id == R.id.homeAdmin) { //Home page by default
                        return true;

                    } else if (id == R.id.chatsAdmin) {
                        // Handle chats navigation
                        startActivity(new Intent(getApplicationContext(), AdminChatsPage.class));
                        overridePendingTransition(0, 0);
                        return true;

                    } else if (id == R.id.paymentsAdmin) {
                        // Handle payments navigation
                        startActivity(new Intent(getApplicationContext(), AdminPaymentsPage.class));
                        overridePendingTransition(0, 0);
                        return true;

                    } else if (id == R.id.profileAdmin) {
                        // Handle profile navigation
                        startActivity(new Intent(getApplicationContext(), AdminProfilePage.class));
                        overridePendingTransition(0, 0);
                        return true;
                    }

                    return false;
                }
            });
    }
}


