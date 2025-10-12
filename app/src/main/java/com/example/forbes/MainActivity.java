package com.example.forbes;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    String[] names;
    String[] netWorths = {
            "$86 B", "$75.6 B", "$72.8 B", "$71.3 B", "$56 B",
            "$54.5 B", "$52.2 B", "$48.3 B", "$48.3 B", "$47.5 B",
            "$41.5 B", "$40.7 B", "$39.8 B", "$39.5 B", "$34.1 B",
            "$34 B", "$33.8 B", "$31.3 B", "$31.2 B", "$30.4 B"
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


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        names = getResources().getStringArray(R.array.forbes);

        List<Person> personList = new ArrayList<>();
        for(int i = 0; i < names.length; i++){
            personList.add(new Person(names[i], flags[i], netWorths[i]));
        }

        ListView lv = findViewById(R.id.list);
        PersonAdapter adapter = new PersonAdapter(this, personList);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((parent, view, position, id) -> {
            String name = ((Person) parent.getItemAtPosition(position)).name;
            String url = "https://www.google.com/search?q=" + name.replace(" ", "+");
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });
    }
}
