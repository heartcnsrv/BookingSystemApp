package com.example.bookingsystem.admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class AdminChatsPage extends AppCompatActivity {

    //DUMMY VARIABLES
    FrameLayout notifications, messages1, messages2, messages3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.admin_chats_page);

        //DUMMY ID
        notifications = findViewById(R.id.notifications);
        messages1 = findViewById(R.id.messages1);
        messages2 = findViewById(R.id.messages2);
        messages3 = findViewById(R.id.messages3);

        notifications.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminNotificationsPage.class));
                finish();
            }
        });

        messages1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminMessagesPage.class));
                finish();
            }
        });

        messages2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminMessagesPage.class));
                finish();
            }
        });

        messages3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), AdminMessagesPage.class));
                finish();
            }
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.admin_bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.chatsAdmin);

        if (bottomNavigationView != null) {
            bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    int id = item.getItemId();

                    if (id == R.id.homeAdmin) {
                        startActivity(new Intent(getApplicationContext(), AdminHomePage.class));
                        overridePendingTransition(0, 0);
                        return true;

                    } else if (id == R.id.chatsAdmin) { //Chats Page by Default
                        return true;

                    } else if (id == R.id.paymentsAdmin) {
                        startActivity(new Intent(getApplicationContext(), AdminPaymentsPage.class));
                        overridePendingTransition(0, 0);
                        return true;

                    } else if (id == R.id.profileAdmin) {
                        startActivity(new Intent(getApplicationContext(), AdminProfilePage.class));
                        overridePendingTransition(0, 0);
                        return true;
                    }

                    return false;
                }
            });
        }
    }
}
