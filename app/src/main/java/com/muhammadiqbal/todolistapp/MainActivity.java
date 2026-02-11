package com.muhammadiqbal.todolistapp;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.muhammadiqbal.todolistapp.adapter.TodoAdapter;
import com.muhammadiqbal.todolistapp.model.Todo;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtTodo;
    Button btnAdd;
    RecyclerView recyclerView;
    ArrayList<Todo> todoList;
    TodoAdapter adapter;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        edtTodo = findViewById(R.id.edtTodo);
        btnAdd = findViewById(R.id.btnAdd);
        recyclerView = findViewById(R.id.recyclerView);

        todoList = new ArrayList<>();
        adapter = new TodoAdapter(todoList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String text = edtTodo.getText().toString();
            if (!text.isEmpty()) {
                todoList.add(new Todo(text));
                adapter.notifyItemInserted(todoList.size() - 1);
                edtTodo.setText("");
            }
        });
    }
}
