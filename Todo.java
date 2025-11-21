package com.example.lastdance;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.CheckBox;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Todo extends AppCompatActivity {

    EditText todoEditText;
    Button addButton, exitButton, removeButton, showProgressButton;
    ListView todoListView;
    ArrayList<Task> todoList; // 할 일 객체 배열
    ArrayAdapter<Task> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.todo);

        todoEditText = findViewById(R.id.todoEditText);
        addButton = findViewById(R.id.addButton);
        removeButton = findViewById(R.id.removeButton);
        exitButton = findViewById(R.id.exitButton);
        showProgressButton = findViewById(R.id.showProgressButton);
        todoListView = findViewById(R.id.todoListView);

        todoList = new ArrayList<>();
        adapter = new ArrayAdapter<Task>(this, R.layout.todo_item, todoList) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = getLayoutInflater().inflate(R.layout.todo_item, parent, false);
                }

                Task task = getItem(position);

                TextView textView = convertView.findViewById(R.id.todoText);
                CheckBox checkBox = convertView.findViewById(R.id.checkBox);

                if (task != null) {
                    textView.setText(task.getTask());
                    checkBox.setChecked(task.isCompleted());

                    // 체크박스 상태 변경 이벤트 추가
                    checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                        task.setCompleted(isChecked); // Task 객체의 상태 업데이트
                    });
                }

                return convertView;
            }
        };

        todoListView.setAdapter(adapter);
        todoListView.setChoiceMode(ListView.CHOICE_MODE_SINGLE); // 단일 선택 모드

        // 항목 클릭 이벤트 추가
        todoListView.setOnItemClickListener((parent, view, position, id) -> {
            todoListView.setItemChecked(position, true);
            Toast.makeText(Todo.this, "선택된 항목: " + todoList.get(position).getTask(), Toast.LENGTH_SHORT).show();
        });

        // 추가 버튼 클릭
        addButton.setOnClickListener(v -> {
            String newTaskText = todoEditText.getText().toString().trim();
            if (!newTaskText.isEmpty()) {
                Task newTask = new Task(newTaskText, false);
                todoList.add(newTask);
                adapter.notifyDataSetChanged();
                todoEditText.setText("");
            } else {
                Toast.makeText(Todo.this, "할 일을 입력해주세요.", Toast.LENGTH_SHORT).show();
            }
        });

        // 삭제 버튼 클릭
        removeButton.setOnClickListener(v -> {
            int position = todoListView.getCheckedItemPosition();
            if (position != ListView.INVALID_POSITION) {
                todoList.remove(position);
                adapter.notifyDataSetChanged();
                todoListView.clearChoices();
            } else {
                Toast.makeText(Todo.this, "삭제할 항목을 선택하세요.", Toast.LENGTH_SHORT).show();
            }
        });

        // 종료 버튼
        exitButton.setOnClickListener(v -> finishAffinity());

        // 진행 상태 보기 버튼
        showProgressButton.setOnClickListener(v -> {
            int totalTasks = todoList.size();
            int completedTasks = 0;
            for (Task task : todoList) {
                if (task.isCompleted()) {
                    completedTasks++;
                }
            }
            if (totalTasks > 0) {
                double progress = (completedTasks / (double) totalTasks) * 100;
                Toast.makeText(Todo.this, "진행 상태: " + (int) progress + "%", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(Todo.this, "할 일이 없습니다.", Toast.LENGTH_SHORT).show();
            }
        });
    }

}
