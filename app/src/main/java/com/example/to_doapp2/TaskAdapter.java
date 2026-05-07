package com.example.to_doapp2;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<Task> taskList;

    public TaskAdapter(List<Task> taskList) {
        this.taskList = taskList;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.tvTitle.setText(task.getTitle());

        // First, we'll see if there should be a strike-through or not.
        updateStrikeThrough(holder.tvTitle, task.isDone());

        // Checkbox state (remember to setChecked before setOnCheckedChangeListener)
        holder.cbTask.setOnCheckedChangeListener(null);
        holder.cbTask.setChecked(task.isDone());

        // What happens when you click the checkbox?
        holder.cbTask.setOnCheckedChangeListener((buttonView, isChecked) -> {
            task.setDone(isChecked); // දත්තය update කරනවා
            updateStrikeThrough(holder.tvTitle, isChecked);
        });

        // How to delete when you click the Delete Button
        holder.btnDelete.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                taskList.remove(currentPosition);
                notifyItemRemoved(currentPosition);
                notifyItemRangeChanged(currentPosition, taskList.size());
            }
        });

        // When the Edit Button is clicked
        holder.btnEdit.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                // HomeActivity එකේ තියෙන Edit Dialog එකට මේ position එක යවනවා
                if (v.getContext() instanceof HomeActivity) {
                    ((HomeActivity) v.getContext()).showEditDialog(currentPosition);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    // The logic that draws a line through the letters
    private void updateStrikeThrough(TextView tv, boolean isDone) {
        if (isDone) {
            tv.setPaintFlags(tv.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            tv.setPaintFlags(tv.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;
        CheckBox cbTask;
        ImageButton btnEdit, btnDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTaskTitle);
            cbTask = itemView.findViewById(R.id.cbTask);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}