package com.muhammadiqbal.todolistapp.adapter;

import android.graphics.Paint;
import android.view.*;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.muhammadiqbal.todolistapp.R;
import com.muhammadiqbal.todolistapp.model.Todo;
import java.util.List;

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.ViewHolder> {

    List<Todo> todos;

    public TodoAdapter(List<Todo> todos) {
        this.todos = todos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_todo, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Todo todo = todos.get(pos);
        h.txtTitle.setText(todo.title);
        h.checkBox.setChecked(todo.isDone);

        if (todo.isDone) {
            h.txtTitle.setPaintFlags(h.txtTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            h.txtTitle.setPaintFlags(h.txtTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        h.checkBox.setOnCheckedChangeListener((btn, checked) -> {
            todo.isDone = checked;
            notifyItemChanged(pos);
        });
    }

    @Override
    public int getItemCount() {
        return todos.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle;
        CheckBox checkBox;

        ViewHolder(View v) {
            super(v);
            txtTitle = v.findViewById(R.id.txtTitle);
            checkBox = v.findViewById(R.id.checkDone);
        }
    }
}
