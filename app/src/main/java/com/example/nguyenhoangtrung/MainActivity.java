package com.example.nguyenhoangtrung;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private ContactAdapter adapter;
    private ArrayList<Contact> contactList;
    private ArrayList<Contact> filteredList;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "contacts_prefs";
    private static final String CONTACTS_KEY = "contacts";
    private EditText edtSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        edtSearch = findViewById(R.id.edtSearch);
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);

        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        contactList = loadContacts();
        filteredList = new ArrayList<>(contactList);

        adapter = new ContactAdapter(filteredList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);


        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddContactActivity.class);
            startActivity(intent);
        });

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterContacts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        contactList.clear();
        contactList.addAll(loadContacts());
        filterContacts(edtSearch.getText().toString()); // Giữ kết quả tìm nếu có
    }

    private ArrayList<Contact> loadContacts() {
        String json = sharedPreferences.getString(CONTACTS_KEY, "[]");
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Contact>>() {}.getType();
        return gson.fromJson(json, type);
    }

    private void filterContacts(String keyword) {
        filteredList.clear();
        if (keyword.isEmpty()) {
            filteredList.addAll(contactList);
        } else {
            for (Contact c : contactList) {
                if (c.getName().toLowerCase().contains(keyword.toLowerCase())
                        || c.getPhone().contains(keyword)) {
                    filteredList.add(c);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}
