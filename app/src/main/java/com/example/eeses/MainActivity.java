package com.example.eeses;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    Note note1 = new Note();
    note1.title = "LAb3";
    note1.content = "Do and sent Lab3 befer due dsta";
    note1.createdDate =" 22/04/2026 ";
    note1.getSummary();

    User user1 = new User();

user1.name = "LAb3";
user1.gender=   "ชาย";
user1.userid=  "21564586";
user1.email="gghugfyu@gmail.com";










}