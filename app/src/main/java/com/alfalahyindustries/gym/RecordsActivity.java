package com.alfalahyindustries.gym;




import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class RecordsActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> data;
    ArrayList<String> ids;
    ArrayAdapter<String> adapter;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_records);

        listView = findViewById(R.id.listView);
        data = new ArrayList<>();
        ids = new ArrayList<>();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, data);

        listView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        loadData();

        listView.setOnItemLongClickListener((a, view, position, id) -> {
            deleteRecord(ids.get(position));
            return true;
        });
    }

    void loadData() {
        data.clear();
        ids.clear();

        db.collection("gymRecords")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {

                        String exercise = doc.getString("exercise");
                        String weight = doc.getString("weight");
                        String date = doc.getString("date");

                        data.add(date + " | " + exercise + " - " + weight + " KG");
                        ids.add(doc.getId());
                    }

                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }

    void deleteRecord(String docId) {
        db.collection("gymRecords")
                .document(docId)
                .delete()
                .addOnSuccessListener(a -> {
                    Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                    loadData();
                });
    }
}
