package com.example.forbes;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private EditText searchEditText;
    private Spinner sortSpinner;
    private PersonAdapter adapter;
    private ArrayList<Person> personList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        searchEditText = findViewById(R.id.searchEditText);
        sortSpinner = findViewById(R.id.sortSpinner);

        // 📊 Данные
        String[] names = getResources().getStringArray(R.array.forbes);
        String[] netWorths = {
                "$177 B", "$151 B", "$150 B", "$138 B", "$124 B",
                "$97 B", "$96 B", "$94 B", "$90 B", "$89 B",
                "$84 B", "$77 B", "$76 B", "$71 B", "$69 B",
                "$67 B", "$65 B", "$64 B", "$63 B", "$61 B"
        };
        int[] flags = {
                R.drawable.flag_united_states, R.drawable.flag_united_states, R.drawable.flag_united_states,
                R.drawable.flag_spain, R.drawable.flag_united_states,
                R.drawable.flag_mexico, R.drawable.flag_united_states, R.drawable.flag_united_states,
                R.drawable.flag_united_states, R.drawable.flag_united_states,
                R.drawable.flag_france, R.drawable.flag_united_states, R.drawable.flag_united_states,
                R.drawable.flag_france, R.drawable.flag_united_states,
                R.drawable.flag_united_states, R.drawable.flag_united_states, R.drawable.flag_china,
                R.drawable.flag_hong_kong, R.drawable.flag_united_states
        };

        // 🔹 Формируем список Person
        personList = new ArrayList<>();
        for (int i = 0; i < names.length; i++) {
            personList.add(new Person(names[i], flags[i], netWorths[i]));
        }

        adapter = new PersonAdapter(this, personList);
        listView.setAdapter(adapter);

        // 🔍 Поиск
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // ⚙️ Сортировка через Spinner
        String[] sortOptions = {"💰 По состоянию", "🔤 По алфавиту", "🌍 По стране"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, sortOptions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sortSpinner.setAdapter(spinnerAdapter);

        sortSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                switch (position) {
                    case 0: adapter.sortByNetWorth(); break;
                    case 1: adapter.sortByName(); break;
                    case 2: adapter.sortByCountry(); break;
                }
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    // 🔍 Фильтрация (поиск по имени)
    private void filterList(String query) {
        query = query.toLowerCase();
        ArrayList<Person> filtered = new ArrayList<>();
        for (Person p : personList) {
            if (p.name.toLowerCase().contains(query)) {
                filtered.add(p);
            }
        }
        adapter = new PersonAdapter(this, filtered);
        listView.setAdapter(adapter);
    }


}
