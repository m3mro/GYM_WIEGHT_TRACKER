package com.alfalahyindustries.gym;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class HomeActivity extends AppCompatActivity {

    EditText exerciseInput, weightInput;
    Button saveBtn, goRecords,goProgress;
    FirebaseFirestore db;
    FirebaseAuth auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        exerciseInput = findViewById(R.id.exerciseInput);
        weightInput = findViewById(R.id.weightInput);
        saveBtn = findViewById(R.id.saveBtn);
        goRecords = findViewById(R.id.goRecords);
        goProgress = findViewById(R.id.goProgress);



        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();


        saveBtn.setOnClickListener(v -> saveRecord());


        goRecords.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, RecordsActivity.class))
        );

        goProgress.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ProgressActivity.class))
        );

    }

    void saveRecord() {
        String exercise = exerciseInput.getText().toString().trim();
        String weight = weightInput.getText().toString().trim();

        if (exercise.isEmpty() || weight.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String date = java.text.DateFormat.getDateInstance().format(new Date());

        Map<String, Object> record = new HashMap<>();
        record.put("exercise", exercise);
        record.put("weight", weight);
        record.put("date", date);

        db.collection("gymRecords")
                .add(record)
                .addOnSuccessListener(a -> Toast.makeText(this, "Saved Successfully!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }
}
