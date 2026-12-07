package com.talal.mytaskmanager;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface TaskDao {

    @Insert
    void insertTask(TaskTicket task);

    @Update
    void updateTask(TaskTicket task);

    @Delete
    void deleteTask(TaskTicket task);

    @Query("SELECT * FROM tasks ORDER BY id DESC")
    List<TaskTicket> getAllTasks();
}