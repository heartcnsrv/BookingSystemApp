package com.example.bookingsystem.admin;

import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.renderscript.ScriptGroup;
import android.text.TextUtils;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookingsystem.R;
import com.example.bookingsystem.objectClass.RoomDetailsAndInformation;
import com.example.bookingsystem.startApp.SignInPage;
import com.example.bookingsystem.startApp.SignUpPage;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AddRoomPage extends AppCompatActivity {

    private TextView name, details, price, location;
    private ImageView image;
    private Button saveButton, backButton;
    private RoomDetailsAndInformation roomInfo;
    private FirebaseFirestore firestore;
    private StorageReference reference;
    private DocumentReference docReference;
    private final int PICK_IMAGE_REQUEST = 1;
    private Map<String, Object> roomDetailsAndInformation = new HashMap<>();
    private Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.admin_add_room_page);

        //Redirects back to sign in page when button is pressed by the user
        Button back = findViewById(R.id.backButtonAdmin);
        back.setOnClickListener(view -> {
            Intent backPage = new Intent(AddRoomPage.this, AdminHomePage.class); //Current page to Sign in page
            startActivity(backPage);
        });

        //Implement id to variables
        name = findViewById(R.id.roomName);
        details = findViewById(R.id.roomDetails);
        price = findViewById(R.id.roomPrice);
        location = findViewById(R.id.roomLocation);
        image = findViewById(R.id.roomImage);
        saveButton = findViewById(R.id.saveButton);

        //Object and Firebase instances
        roomInfo = new RoomDetailsAndInformation();
        firestore = FirebaseFirestore.getInstance();
        reference = FirebaseStorage.getInstance().getReference("Room Uploads"); //Reference for file upload

        //Action that will take place when add image is pressed by admin user
        image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                startActivityForResult(Intent.createChooser(intent, "Select Image"), PICK_IMAGE_REQUEST);
            }
        });

        //Save room information to database
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String roomName, roomDetails, roomPrice, roomLocation;

                //Convert Edit text values to string
                roomName = String.valueOf(name.getText());
                roomDetails = String.valueOf(details.getText());
                roomPrice = String.valueOf(price.getText());
                roomLocation = String.valueOf(location.getText());

                /*Sets the values for room information and details
                * Saves room information inside the database
                * Checks if all text and image input are not empty
                * Proceeds to save data to database once all requirements are validated
                */
                if (imageUri == null) {
                    Toast.makeText(AddRoomPage.this, "Please insert image", Toast.LENGTH_SHORT).show();
                    image.requestFocus();
                }

                if(TextUtils.isEmpty(roomName)) {
                    name.setError("Insert Name");
                    name.requestFocus();
                }

                if (TextUtils.isEmpty(roomDetails)) {
                    details.setError("Insert Details");
                    details.requestFocus();
                }

                if (TextUtils.isEmpty(roomPrice)) {
                    price.setError("Insert Price");
                    price.requestFocus();
                }

                if (TextUtils.isEmpty(roomLocation)) {
                    location.setError("Insert room location");
                    location.requestFocus();
                }

                else {
                    //Sets the values for room information and details
                    roomInfo.setRoomName(roomName);
                    roomInfo.setRoomDetails(roomDetails);
                    roomInfo.setRoomPrice(roomPrice);
                    roomInfo.setRoomLocation(roomLocation);

                    docReference = firestore.collection("Rooms").document(roomInfo.getRoomName());

                    //Places information inside the reference
                    roomDetailsAndInformation.put("roomName", roomName);
                    roomDetailsAndInformation.put("roomDetails", roomDetails);
                    roomDetailsAndInformation.put("roomPrice", roomPrice);
                    roomDetailsAndInformation.put("roomLocation", roomLocation);

                    docReference.set(roomDetailsAndInformation); //Places the room details inside the database

                    //Sends a pop up message to the user if room was successfully added
                    Toast.makeText(AddRoomPage.this, "Room Successfully Added", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(AddRoomPage.this, AdminHomePage.class)); //Redirects admin user from add room page to the admin home page
                    finish(); //Does not let the user admin go back to past task after room details upload
                }
            }
        });
    }

    //Uploads Image file into the database
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            image.setImageURI(imageUri);

            //Sets the file name for the image uploaded by the admin user
            StorageReference fileReference = reference.child(System.currentTimeMillis() + "." + getFileExtension(imageUri));

            //Uploads and displays the image in the database storage and add room page
            fileReference.putFile(imageUri).addOnSuccessListener(taskSnapshot -> {
                Toast.makeText(AddRoomPage.this, "Upload Successful", Toast.LENGTH_SHORT).show();

                fileReference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() { //Retrieves the url of the image stored in the storage
                    @Override
                    public void onSuccess(Uri uri) {
                        roomInfo.setRoomImage(uri.toString()); //Sets the uri as the image url in object class
                        roomDetailsAndInformation.put("roomImage", uri.toString()); //Uploads the url of the image to the firebase
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(AddRoomPage.this, e.getMessage(), Toast.LENGTH_SHORT).show(); //Error message if url upload in database fails
                    }
                });

                displayImage(fileReference); //Displays the image uploaded in the admin add room page

            }).addOnFailureListener(e -> {
                Toast.makeText(AddRoomPage.this, e.getMessage(), Toast.LENGTH_SHORT).show(); //Error message if failed to upload the image inside the database
            });
        }
    }

    //Gets the file extension of the image that will be uploaded by admin user
    private String getFileExtension(Uri uri) {
        ContentResolver contentResolver = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(contentResolver.getType(uri));
    }

    //Displays image in the add room page
    private void displayImage(StorageReference fileImageReference) {
        StorageReference imageReference = fileImageReference; //Retrieves file location in database to display image in admin app

        final File localFile = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "image.jpg");
        imageReference.getFile(localFile).addOnSuccessListener(taskSnapshot -> {
            Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
            image.setImageBitmap(bitmap);

        }).addOnFailureListener(e -> {
            Toast.makeText(AddRoomPage.this, e.getMessage(), Toast.LENGTH_SHORT).show();
        });
    }
}
