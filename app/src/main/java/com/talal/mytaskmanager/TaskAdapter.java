package com.talal.mytaskmanager;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private final List<TaskTicket> ticketList;

    public TaskAdapter(List<TaskTicket> ticketList) {
        this.ticketList = ticketList;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_ticket, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskTicket ticket = ticketList.get(position);
        holder.bind(ticket);
    }

    @Override
    public int getItemCount() {
        return ticketList.size();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivItemImage;
        private final TextView tvTitle;
        private final TextView tvLocation;
        private final TextView tvStatus;


        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            ivItemImage = itemView.findViewById(R.id.ivItemImage);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }

        public void bind(final TaskTicket ticket) {
            tvTitle.setText(ticket.getTitle());
            tvLocation.setText("Location: " + ticket.getLocation());
            tvStatus.setText("Status: " + ticket.getStatus());

            if (ticket.getImageUri() != null && !ticket.getImageUri().isEmpty()) {
                try {
                    ivItemImage.setImageURI(Uri.parse(ticket.getImageUri()));
                } catch (Exception e) {
                    ivItemImage.setImageResource(android.R.drawable.ic_menu_gallery);
                }
            } else {
                ivItemImage.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        }
    }
}