package com.talal.mytaskmanager;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "tasks")
public class TaskTicket implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String title;
    private String location;
    private String status;
    private String imageUri;

    public TaskTicket(String title, String location, String status, String imageUri) {
        this.title = title;
        this.location = location;
        this.status = status;
        this.imageUri = imageUri;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImageUri() { return imageUri; }
    public void setImageUri(String imageUri) { this.imageUri = imageUri; }
}