package com.talal.mytaskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class AddTaskActivity extends AppCompatActivity {

    private ImageView ivTaskPreview;
    private TextInputEditText etTaskTitle, etTaskLocation;
    private Spinner spinnerStatus;
    private String selectedImageUri = "";

    private final ActivityResultLauncher<String[]> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null) {
                    try {
                        getContentResolver().takePersistableUriPermission(
                                uri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION
                        );
                    } catch (Exception ignored) {
                    }
                    selectedImageUri = uri.toString();
                    ivTaskPreview.setImageURI(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        ivTaskPreview = findViewById(R.id.ivTaskPreview);
        etTaskTitle = findViewById(R.id.etTaskTitle);
        etTaskLocation = findViewById(R.id.etTaskLocation);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        Button btnSelectImage = findViewById(R.id.btnSelectImage);
        Button btnSaveTask = findViewById(R.id.btnSaveTask);

        String[] statuses = {"Pending", "In Progress", "Completed"};
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                statuses
        );
        spinnerStatus.setAdapter(statusAdapter);

        btnSelectImage.setOnClickListener(v ->
                imagePickerLauncher.launch(new String[]{"image/*"})
        );

        btnSaveTask.setOnClickListener(v -> saveTaskToDatabase());
    }

    private void saveTaskToDatabase() {
        String title = etTaskTitle.getText() != null ? etTaskTitle.getText().toString().trim() : "";
        String location = etTaskLocation.getText() != null ? etTaskLocation.getText().toString().trim() : "";
        String status = spinnerStatus.getSelectedItem().toString();

        if (title.isEmpty()) {
            etTaskTitle.setError("Please enter a task title");
            return;
        }
        if (location.isEmpty()) {
            etTaskLocation.setError("Please enter a location");
            return;
        }

        TaskTicket newTask = new TaskTicket(title, location, status, selectedImageUri);
        AppDatabase.getInstance(this).taskDao().insertTask(newTask);

        Toast.makeText(this, "Task saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}