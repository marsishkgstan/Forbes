package com.example.forbes;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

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
        if(convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        }

        Person person = personList.get(position);

        ImageView flag = convertView.findViewById(R.id.flag);
        TextView name = convertView.findViewById(R.id.name);
        TextView netWorth = convertView.findViewById(R.id.net_worth);

        flag.setImageResource(person.flagResId);
        name.setText(person.name);
        netWorth.setText(person.netWorth);

        return convertView;
    }
}
