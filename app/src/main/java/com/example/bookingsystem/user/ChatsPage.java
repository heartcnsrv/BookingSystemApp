package com.example.bookingsystem.user;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.example.bookingsystem.admin.AdminMessagesPage;
import com.example.bookingsystem.admin.AdminNotificationsPage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class ChatsPage extends AppCompatActivity {

    FrameLayout notifications, messages1, messages2, messages3;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.user_chats_page);

        //DUMMY ID
        notifications = findViewById(R.id.notifications);
        messages1 = findViewById(R.id.messages1);
        messages2 = findViewById(R.id.messages2);
        messages3 = findViewById(R.id.messages3);

        notifications.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), NotificationsPage.class));
                finish();
            }
        });

        messages1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), MessagesPage.class));
                finish();
            }
        });

        messages2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), MessagesPage.class));
                finish();
            }
        });

        messages3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), MessagesPage.class));
                finish();
            }
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Set the default selected item
        bottomNavigationView.setSelectedItemId(R.id.home);

        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.chat) { //Home page by default
                    return true;

                } else if (id == R.id.home) {
                    // Handle chats navigation
                    startActivity(new Intent(getApplicationContext(), HomePage.class));
                    overridePendingTransition(0, 0);
                    return true;

                } else if (id == R.id.favorites) {
                    // Handle payments navigation
                    startActivity(new Intent(getApplicationContext(), FavoritesPage.class));
                    overridePendingTransition(0, 0);
                    return true;

                } else if (id == R.id.profile) {
                    // Handle profile navigation
                    startActivity(new Intent(getApplicationContext(), UserProfilePage.class));
                    overridePendingTransition(0, 0);
                    return true;
                }

                return false;
            }
        });
    }
}
