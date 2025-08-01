package com.example.bookingsystem.admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.example.bookingsystem.startApp.SignInPage;
import com.example.bookingsystem.user.UserProfilePage;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.auth.FirebaseAuth;

public class AdminProfilePage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.admin_profile_page);

        BottomNavigationView bottomNavigationView = findViewById(R.id.admin_bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.profileAdmin);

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

                    } else if (id == R.id.paymentsAdmin) {
                        startActivity(new Intent(getApplicationContext(), AdminPaymentsPage.class));
                        overridePendingTransition(0, 0);
                        return true;

                    } else if (id == R.id.profileAdmin) { //Profile Page by default
                        return true;
                    }

                    return false;
                }
            });

            // Log out functionality
            Button logoutButton = findViewById(R.id.adminLogOut);
            logoutButton.setOnClickListener(v -> {
                // Log out the user from Firebase
                FirebaseAuth.getInstance().signOut();

                // Create an Intent to navigate to the SignInPage
                Intent signInIntent = new Intent(AdminProfilePage.this, SignInPage.class);

                // Add flags to clear the activity stack
                signInIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                // Start the SignInPage activity and finish the ProfileActivity
                startActivity(signInIntent);
                finish();   // Close tge ProfileActivity
            });
        }
    }
}
