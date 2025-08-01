package com.example.bookingsystem.user;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.example.bookingsystem.startApp.SignInPage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.auth.FirebaseAuth;

public class UserProfilePage extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.user_profile_page);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Set the default selected item
        bottomNavigationView.setSelectedItemId(R.id.home);

        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.profile) { //Home page by default
                    return true;

                } else if (id == R.id.chat) {
                    // Handle chats navigation
                    startActivity(new Intent(getApplicationContext(), ChatsPage.class));
                    overridePendingTransition(0, 0);
                    return true;

                } else if (id == R.id.favorites) {
                    // Handle payments navigation
                    startActivity(new Intent(getApplicationContext(), FavoritesPage.class));
                    overridePendingTransition(0, 0);
                    return true;

                } else if (id == R.id.home) {
                    // Handle profile navigation
                    startActivity(new Intent(getApplicationContext(), HomePage.class));
                    overridePendingTransition(0, 0);
                    return true;
                }

                return false;
            }
        });

        // Log out functionality
        Button logoutButton = findViewById(R.id.userLogOut);
        logoutButton.setOnClickListener(v -> {
            // Log out the user from Firebase
            FirebaseAuth.getInstance().signOut();

            // Create an Intent to navigate to the SignInPage
            Intent signInIntent = new Intent(UserProfilePage.this, SignInPage.class);

            // Add flags to clear the activity stack
            signInIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            // Start the SignInPage activity and finish the ProfileActivity
            startActivity(signInIntent);
            finish();   // Close tge ProfileActivity
        });
    }
}
