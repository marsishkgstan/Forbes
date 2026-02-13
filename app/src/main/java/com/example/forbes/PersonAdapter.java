package com.example.forbes;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PersonAdapter extends BaseAdapter {

    private Context context;
    private List<Person> personList;

    public PersonAdapter(Context context, List<Person> personList) {
        this.context = context;
        this.personList = personList;
    }

    @Override
    public int getCount() {
        return personList.size();
    }

    @Override
    public Object getItem(int position) {
        return personList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null)
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);

        ImageView flag = convertView.findViewById(R.id.flag);
        TextView name = convertView.findViewById(R.id.name);
        TextView netWorth = convertView.findViewById(R.id.net_worth);

        Person person = personList.get(position);

        flag.setImageResource(person.flagResId);
        name.setText(person.name);
        netWorth.setText(person.netWorth);

        return convertView;
    }

    // СОРТИРОВКА ПО СОСТОЯНИЮ
    public void sortByNetWorth() {
        Collections.sort(personList, (p1, p2) -> {
            double w1 = parseNetWorth(p1.netWorth);
            double w2 = parseNetWorth(p2.netWorth);
            return Double.compare(w2, w1); // по убыванию
        });
        notifyDataSetChanged();
    }

    // СОРТИРОВКА ПО ИМЕНИ
    public void sortByName() {
        Collections.sort(personList, Comparator.comparing(p -> p.name));
        notifyDataSetChanged();
    }

    // СОРТИРОВКА ПО СТРАНЕ
    public void sortByCountry() {
        Collections.sort(personList, Comparator.comparingInt(p -> p.flagResId));
        notifyDataSetChanged();
    }

    private double parseNetWorth(String netWorth) {
        try {
            String clean = netWorth.replace("$", "").replace("B", "").trim();
            return Double.parseDouble(clean);
        } catch (Exception e) {
            return 0;
        }
    }
}
