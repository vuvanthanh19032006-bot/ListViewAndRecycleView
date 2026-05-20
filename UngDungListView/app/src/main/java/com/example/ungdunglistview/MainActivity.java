package com.example.ungdunglistview;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private EditText edtSubject;
    private Button btnAdd, btnClear, btnShowListView, btnShowRecyclerView;
    private TextView tvListTitle;
    private ListView listViewSubjects;
    private RecyclerView recyclerViewSubjects;

    private ArrayList<String> subjectList;
    private SubjectListAdapter listAdapter;
    private SubjectRecyclerAdapter recyclerAdapter;

    private boolean isListViewMode = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupData();
        setupListView();
        setupRecyclerView();
        setupEvents();
        switchDisplayMode(true);
    }

    private void initViews() {
        edtSubject = findViewById(R.id.edtSubject);
        btnAdd = findViewById(R.id.btnAdd);
        btnClear = findViewById(R.id.btnClear);
        btnShowListView = findViewById(R.id.btnShowListView);
        btnShowRecyclerView = findViewById(R.id.btnShowRecyclerView);
        tvListTitle = findViewById(R.id.tvListTitle);
        listViewSubjects = findViewById(R.id.listViewSubjects);
        recyclerViewSubjects = findViewById(R.id.recyclerViewSubjects);
    }

    private void setupData() {
        subjectList = new ArrayList<>();
        subjectList.add("Lập trình Android");
        subjectList.add("Cơ sở dữ liệu");
        subjectList.add("Lập trình Java");
        subjectList.add("Thiết kế Web");
        subjectList.add("Cấu trúc dữ liệu và giải thuật");
    }

    private void setupListView() {
        listAdapter = new SubjectListAdapter(this, subjectList);
        listViewSubjects.setAdapter(listAdapter);
    }

    private void setupRecyclerView() {
        recyclerAdapter = new SubjectRecyclerAdapter(subjectList, subjectName -> {
            Toast.makeText(
                    MainActivity.this,
                    "Bạn đã chọn: " + subjectName,
                    Toast.LENGTH_SHORT
            ).show();
        });

        recyclerViewSubjects.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewSubjects.setAdapter(recyclerAdapter);
    }

    private void setupEvents() {
        btnAdd.setOnClickListener(v -> addSubject());

        btnClear.setOnClickListener(v -> clearAllSubjects());

        btnShowListView.setOnClickListener(v -> switchDisplayMode(true));

        btnShowRecyclerView.setOnClickListener(v -> switchDisplayMode(false));

        listViewSubjects.setOnItemClickListener((parent, view, position, id) -> {
            String selectedSubject = subjectList.get(position);
            Toast.makeText(
                    MainActivity.this,
                    "Bạn đã chọn: " + selectedSubject,
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    private void addSubject() {
        String subjectName = edtSubject.getText().toString().trim();

        if (subjectName.isEmpty()) {
            edtSubject.setError("Vui lòng nhập tên môn học");
            Toast.makeText(this, "Bạn chưa nhập tên môn học", Toast.LENGTH_SHORT).show();
            return;
        }

        subjectList.add(subjectName);

        notifyAdapters();
        updateTitle();

        edtSubject.setText("");
        edtSubject.requestFocus();

        Toast.makeText(this, "Đã thêm: " + subjectName, Toast.LENGTH_SHORT).show();
    }

    private void clearAllSubjects() {
        if (subjectList.isEmpty()) {
            Toast.makeText(this, "Danh sách hiện đang trống", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Xóa tất cả môn học?")
                .setMessage("Bạn có chắc chắn muốn làm rỗng danh sách không?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    subjectList.clear();
                    notifyAdapters();
                    updateTitle();
                    Toast.makeText(this, "Đã xóa tất cả môn học", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void notifyAdapters() {
        listAdapter.notifyDataSetChanged();
        recyclerAdapter.notifyDataSetChanged();
    }

    private void updateTitle() {
        if (isListViewMode) {
            tvListTitle.setText("Danh sách môn học - ListView (" + subjectList.size() + " môn)");
        } else {
            tvListTitle.setText("Danh sách môn học - RecyclerView (" + subjectList.size() + " môn)");
        }
    }

    private void switchDisplayMode(boolean showListView) {
        isListViewMode = showListView;

        if (showListView) {
            listViewSubjects.setVisibility(View.VISIBLE);
            recyclerViewSubjects.setVisibility(View.GONE);

            btnShowListView.setBackgroundResource(R.drawable.bg_btn_mode_active);
            btnShowRecyclerView.setBackgroundResource(R.drawable.bg_btn_mode_normal);

            btnShowListView.setTextColor(0xFFFFFFFF);
            btnShowRecyclerView.setTextColor(0xFF2563EB);
        } else {
            listViewSubjects.setVisibility(View.GONE);
            recyclerViewSubjects.setVisibility(View.VISIBLE);

            btnShowListView.setBackgroundResource(R.drawable.bg_btn_mode_normal);
            btnShowRecyclerView.setBackgroundResource(R.drawable.bg_btn_mode_active);

            btnShowListView.setTextColor(0xFF2563EB);
            btnShowRecyclerView.setTextColor(0xFFFFFFFF);
        }

        updateTitle();
    }
}