package com.example.bookingsystem.admin;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class AdminPaymentsPage extends AppCompatActivity {

    //DUMMY VARIABLES
    TextView payment1, payment2, payment3, payment4, payment5, payment6, payment7, payment8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.admin_payments_page);

        //DUMMY IDS
        payment1 = findViewById(R.id.paymentDetails1);
        payment2 = findViewById(R.id.paymentDetails2);
        payment3 = findViewById(R.id.paymentDetails3);
        payment4 = findViewById(R.id.paymentDetails4);
        payment5 = findViewById(R.id.paymentDetails5);
        payment6 = findViewById(R.id.paymentDetails6);
        payment7 = findViewById(R.id.paymentDetails7);
        payment8 = findViewById(R.id.paymentDetails8);

        payment1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        payment1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        payment2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        payment3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        payment4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        payment5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        payment6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        payment7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        payment8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminPaymentDetailsPage.class));
                finish();
            }
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.admin_bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.paymentsAdmin);

        if (bottomNavigationView != null) {
            bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    int id = item.getItemId();

                    if (id == R.id.homeAdmin) {
                        startActivity(new Intent(getApplicationContext(), AdminHomePage.class));
                        overridePendingTransition(0, 0);
                        return true;

                    } else if (id == R.id.chatsAdmin) {
                        startActivity(new Intent(getApplicationContext(), AdminChatsPage.class));
                        overridePendingTransition(0, 0);
                        return true;

                    } else if (id == R.id.paymentsAdmin) { //Payments Page By default
                        return true;

                    } else if (id == R.id.profileAdmin) {
                        startActivity(new Intent(getApplicationContext(), AdminProfilePage.class));
                        overridePendingTransition(0, 0);
                        return true;
                    }

                    return false;
                }
            });
        } else {
            Log.e("AdminPaymentsPage", "BottomNavigationView is null. Check the layout file.");
        }
    }

}
