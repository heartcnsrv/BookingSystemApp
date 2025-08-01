package com.example.bookingsystem.user;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookingsystem.R;
import com.example.bookingsystem.objectClass.RoomAdapter;
import com.example.bookingsystem.objectClass.RoomDetailsAndInformation;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class HomePage extends AppCompatActivity {
    RecyclerView firstFloorRecyclerView, secondFloorRecyclerView;
    RoomAdapter firstFloorAdapter, secondFloorAdapter;
    List<RoomDetailsAndInformation> firstFloorRooms, secondFloorRooms;
    RoomDetailsAndInformation room;
    FirebaseFirestore firestore = FirebaseFirestore.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.user_home_page);

        firstFloorRecyclerView = findViewById(R.id.firstFloor);
        secondFloorRecyclerView = findViewById(R.id.secondFloor);

        // Call method to retrieve data from Firestore
        databaseInformationRetrieverFirstFloor();
        databaseInformationRetrieverSecondFloor();

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Set the default selected item
        bottomNavigationView.setSelectedItemId(R.id.home);

        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.home) { //Home page by default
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

    private void databaseInformationRetrieverFirstFloor() {
        // First Floor Room List
        firstFloorRooms = new ArrayList<>();
        firstFloorAdapter = new RoomAdapter(this, firstFloorRooms, room -> {
            Intent intent = new Intent(getApplicationContext(), RoomDetails.class);
            intent.putExtra("roomName", room.getRoomName());
            intent.putExtra("roomLocation", room.getRoomLocation());
            startActivity(intent);
        });

        firstFloorRecyclerView.setHasFixedSize(true);
        firstFloorRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        firstFloorRecyclerView.setAdapter(firstFloorAdapter);

        firestore.collection("Rooms")
                .whereEqualTo("roomLocation", "First Floor") // Adjust this query if necessary
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        if (error != null) {
                            Log.e("Firestore Error", error.getMessage());
                            return;
                        }

                        firstFloorRooms.clear(); // Clear the previous data
                        for (DocumentChange documentChange : value.getDocumentChanges()) {
                            if (documentChange.getType() == DocumentChange.Type.ADDED) {
                                room = documentChange.getDocument().toObject(RoomDetailsAndInformation.class);
                                firstFloorRooms.add(room);  // Add new room data
                            }
                        }

                        firstFloorAdapter.notifyDataSetChanged();  // Notify the adapter for first floor
                    }
                });
    }

    private void databaseInformationRetrieverSecondFloor() {
        // Second Floor Room List
        secondFloorRooms = new ArrayList<>();
        secondFloorAdapter = new RoomAdapter(this, secondFloorRooms, room -> {
            Intent intent = new Intent(getApplicationContext(), RoomDetails.class);
            intent.putExtra("roomName", room.getRoomName());
            intent.putExtra("roomLocation", room.getRoomLocation());
            startActivity(intent);
        });

        secondFloorRecyclerView.setHasFixedSize(true);
        secondFloorRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        secondFloorRecyclerView.setAdapter(secondFloorAdapter);

        firestore.collection("Rooms")
                .whereEqualTo("roomLocation", "Second Floor") // Adjust this query if necessary
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        if (error != null) {
                            Log.e("Firestore Error", error.getMessage());
                            return;
                        }

                        secondFloorRooms.clear(); // Clear the previous data
                        for (DocumentChange documentChange : value.getDocumentChanges()) {
                            if (documentChange.getType() == DocumentChange.Type.ADDED) {
                                RoomDetailsAndInformation room = documentChange.getDocument().toObject(RoomDetailsAndInformation.class);
                                secondFloorRooms.add(room);  // Add new room data
                            }
                        }

                        secondFloorAdapter.notifyDataSetChanged();  // Notify the adapter for second floor
                    }
                });
    }
}
