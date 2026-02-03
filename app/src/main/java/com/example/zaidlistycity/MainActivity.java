package com.example.zaidlistycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    //declaring variables so we can reference it later
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    Button btnAddCity;
    Button btnDeleteCity;
    Button btnConfirm;
    EditText etCityName;

    int selectedIndex = -1;

    boolean addMode = false;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        btnAddCity = findViewById(R.id.button_add_city);
        btnDeleteCity = findViewById(R.id.button_delete_city);
        btnConfirm = findViewById(R.id.btn_confirm);
        etCityName = findViewById(R.id.et_city_name);

        String[] cities = {"Edmonton","Vancouver","London","Moscow","Karachi","Vienna","New Delhi","Tokyo","Beijing","Sydney"};


        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
            Toast.makeText(this, "Selected: " + dataList.get(position), Toast.LENGTH_SHORT).show();
        });

        btnAddCity.setOnClickListener(v -> {
            addMode = true;
            etCityName.setText("");       // clear input
            etCityName.requestFocus();    // bring the cursor to the text box
            Toast.makeText(this, "Type a city then press CONFIRM", Toast.LENGTH_SHORT).show();
        });

        btnConfirm.setOnClickListener(v -> {

            if(!addMode){    //dont do anything if add not pressed first
                Toast.makeText(this, "Press ADD city FIRST", Toast.LENGTH_SHORT).show();
                return;
            }

            String newCity = etCityName.getText().toString().trim();

            if (newCity.isEmpty()) {
                Toast.makeText(this, "City name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.add(newCity);
            cityAdapter.notifyDataSetChanged();

            addMode = false;
            etCityName.setText("");
        });

        btnDeleteCity.setOnClickListener(v -> {
            //if nothing selected, dont delete
            if (selectedIndex == -1){
                Toast.makeText(this, "tap a city to delete first", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.remove(selectedIndex);
            cityAdapter.notifyDataSetChanged();
            selectedIndex = -1;
        });
    }
}