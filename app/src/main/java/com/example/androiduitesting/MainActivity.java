package com.example.androiduitesting;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView cityList;
    private EditText newName;
    private LinearLayout nameField;
    private ArrayAdapter<String> cityAdapter;
    private ArrayList<String> dataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI elements
        cityList = findViewById(R.id.city_list);
        newName = findViewById(R.id.editText_name);
        nameField = findViewById(R.id.field_nameEntry);

        Button addButton = findViewById(R.id.button_add);
        Button confirmButton = findViewById(R.id.button_confirm);
        Button clearButton = findViewById(R.id.button_clear);

        // Initialize EMPTY list (no default cities)
        dataList = new ArrayList<>();

        cityAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dataList
        );

        cityList.setAdapter(cityAdapter);

        // Show input field
        addButton.setOnClickListener(v ->
                nameField.setVisibility(View.VISIBLE)
        );

        // Add city
        confirmButton.setOnClickListener(v -> {
            String cityName = newName.getText().toString().trim();

            if (!cityName.isEmpty()) {
                dataList.add(cityName);
                cityAdapter.notifyDataSetChanged();
            }

            newName.setText("");
            nameField.setVisibility(View.INVISIBLE);
        });

        // Clear all
        clearButton.setOnClickListener(v -> {
            dataList.clear();
            cityAdapter.notifyDataSetChanged();
        });

        // Click on city
        cityList.setOnItemClickListener((parent, view, position, id) -> {

            String selectedCity = parent.getItemAtPosition(position).toString();

            Toast.makeText(
                    MainActivity.this,
                    "Clicked: " + selectedCity,
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(MainActivity.this, ShowActivity.class);
            intent.putExtra("city_name", selectedCity);
            startActivity(intent);
        });
    }
}