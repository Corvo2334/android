package com.example.nguyenhoangtrung;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class AddContactActivity extends AppCompatActivity {
    private EditText edtName, edtPhone, edtEmail;
    private Button btnSave;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "contacts_prefs";
    private static final String CONTACTS_KEY = "contacts";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtEmail = findViewById(R.id.edtEmail);
        btnSave = findViewById(R.id.btnSave);

        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        btnSave.setOnClickListener(v -> saveContact());
    }

    private void saveContact() {
        String name = edtName.getText().toString().trim();
        String phone = edtPhone.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Điền đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            return;
        }

        String json = sharedPreferences.getString(CONTACTS_KEY, "[]");
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Contact>>() {}.getType();
        ArrayList<Contact> list = gson.fromJson(json, type);

        list.add(new Contact(name, phone, email));

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(CONTACTS_KEY, gson.toJson(list));
        editor.apply();

        Toast.makeText(this, "Đã lưu!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
