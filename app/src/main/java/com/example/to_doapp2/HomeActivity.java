package com.example.to_doapp2;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import android.widget.TextView;
import android.widget.Button;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView rvTasks;
    private TaskAdapter adapter;
    private List<Task> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // First load the data.
        loadData();

        rvTasks = findViewById(R.id.rvTasks);
        rvTasks.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TaskAdapter(taskList);
        rvTasks.setAdapter(adapter);
        updateEmptyState();

        FloatingActionButton fabAddTask = findViewById(R.id.fabAddTask);
        fabAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showAddTaskDialog();
            }
        });
        // Identifying the CardView in XML
        androidx.cardview.widget.CardView cardProfile = findViewById(R.id.cardProfile);

        // What happens when you click on the profile pic?
        cardProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // The link from HomeActivity to UserInfoActivity (Intent)
                android.content.Intent intent = new android.content.Intent(HomeActivity.this, UserInfoActivity.class);
                startActivity(intent);
            }
        });
    }

    private void showAddTaskDialog() {
        // 1. Inflating layout
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_task, null);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();

        // Making the background transparent (so that the corners of our CardView look nice)
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        // 2. Identifying what is inside the dialog
        TextView tvTitle = dialogView.findViewById(R.id.dialogTitle);
        EditText etInput = dialogView.findViewById(R.id.etTaskInput);
        Button btnCancel = dialogView.findViewById(R.id.btnCancel);
        Button btnDone = dialogView.findViewById(R.id.btnDone);

        // 3. Alignment (to fit the Add dialog)
        tvTitle.setText("Enter the to-do item here");
        btnDone.setText("Add");
        etInput.setHint("Type your task...");

        // If you cancel, close the dialog.
        btnCancel.setOnClickListener(v -> dialog.dismiss());

        // If you click Add, a new task will be added.
        btnDone.setOnClickListener(v -> {
            String taskTitle = etInput.getText().toString();
            if (!taskTitle.isEmpty()) {
                // Creating a new task
                taskList.add(new Task(taskTitle, false));

                // Updating and saving the list.
                adapter.notifyItemInserted(taskList.size() - 1);
                rvTasks.scrollToPosition(taskList.size() - 1);
                saveData();

                dialog.dismiss();
            } else {
                etInput.setError("Please enter a task!");
            }
        });

        dialog.show();
    }

    public void showEditDialog(int position) {
        Task task = taskList.get(position);

        // Inflating the new layout
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_task, null);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();
        // Making the background transparent so that we can see the contents of our CardView
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        // Identifying the things in the dialogue
        TextView tvTitle = dialogView.findViewById(R.id.dialogTitle);
        EditText etInput = dialogView.findViewById(R.id.etTaskInput);
        Button btnCancel = dialogView.findViewById(R.id.btnCancel);
        Button btnDone = dialogView.findViewById(R.id.btnDone);

        // Entering existing details
        tvTitle.setText("Edit your task");
        btnDone.setText("Update");
        etInput.setText(task.getTitle());

        // If you cancel
        btnCancel.setOnClickListener(v -> dialog.dismiss());

        // If you Update
        btnDone.setOnClickListener(v -> {
            String newTitle = etInput.getText().toString();
            if (!newTitle.isEmpty()) {
                taskList.set(position, new Task(newTitle, task.isDone()));
                adapter.notifyItemChanged(position);
                saveData();
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    // The method of saving data
    public void saveData() {
        SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(taskList);
        editor.putString("task_list", json);
        editor.apply();

        updateEmptyState();
    }

    // The method that retrieves the data
    private void loadData() {
        SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("task_list", null);
        Type type = new TypeToken<ArrayList<Task>>() {}.getType();
        taskList = gson.fromJson(json, type);

        if (taskList == null) {
            taskList = new ArrayList<>();
            // Put some sample items to show only for the first time
            taskList.add(new Task("Welcome! Add your tasks", false));
        }
    }

    private void updateEmptyState() {
        View layoutEmpty = findViewById(R.id.layoutEmpty);
        if (taskList.isEmpty()) {
            layoutEmpty.setVisibility(View.VISIBLE); // Show message if list is empty
            rvTasks.setVisibility(View.GONE);       // Hide the list.
        } else {
            layoutEmpty.setVisibility(View.GONE);    // Hide the message if there is data.
            rvTasks.setVisibility(View.VISIBLE);    //  Show the list
        }
    }
}