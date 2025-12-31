package com.alfalahyindustries.gym;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class ProgressActivity extends AppCompatActivity {

    LineChart chart;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        chart = findViewById(R.id.chart);
        db = FirebaseFirestore.getInstance();

        loadChart();
    }



    void loadChart() {
        ArrayList<Entry> points = new ArrayList<>();

        db.collection("gymRecords")
                .get()
                .addOnSuccessListener(query -> {
                    for (QueryDocumentSnapshot doc : query) {
                        String weight = doc.getString("weight");
                        if (weight != null) {

                            points.add(new Entry(points.size(), Float.parseFloat(weight)));
                        }
                    }

                    LineDataSet dataSet = new LineDataSet(points, "Weight Progress");
                    dataSet.setColor(0xFFFFD300);
                    dataSet.setValueTextColor(0xFFFFFFFF);

                    LineData lineData = new LineData(dataSet);
                    chart.setData(lineData);

                    Description d = new Description();
                    d.setText("Progress Over Time");
                    chart.setDescription(d);

                    chart.invalidate();
                });
    }

}

