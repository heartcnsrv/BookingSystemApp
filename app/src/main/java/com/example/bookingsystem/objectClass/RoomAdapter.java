package com.example.bookingsystem.objectClass;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.bookingsystem.R;
import com.example.bookingsystem.user.HomePage;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {
    private Context context;
    private List<RoomDetailsAndInformation> roomList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(RoomDetailsAndInformation room);
    }
    public RoomAdapter(Context context, List<RoomDetailsAndInformation> roomList, OnItemClickListener listener) {
        this.context = context;
        this.roomList = roomList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.room_row_items_home_page, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        RoomDetailsAndInformation room = roomList.get(position);

        holder.roomName.setText(roomList.get(position).getRoomName());
        Glide.with(context).load(roomList.get(position).getRoomImage()).into(holder.image);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onItemClick(room);
                }
            }
        });
    }


    @Override
    public int getItemCount() {
        return roomList.size();
    }

    public static final class RoomViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView roomName;
        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.imageDisplay);
            roomName = itemView.findViewById(R.id.room);
        }
    }
}
