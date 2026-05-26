package com.example.kartkowkaformularze;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class WakacjeAdapter extends ArrayAdapter<Wakacje> {

    public WakacjeAdapter(Context context, List<Wakacje> wakacje) {
        super(context, 0, wakacje);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Wakacje wakacje = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        }

        TextView textView = convertView.findViewById(android.R.id.text1);

        String info = String.format("%s (%s) - %d zł\nOd: %d %s Do: %d %s",
                wakacje.getNazwa(),
                wakacje.getGdzie(),
                wakacje.getCena(),
                wakacje.getDzienOd(),
                wakacje.getMiesiacOd(),
                wakacje.getDzienDo(),
                wakacje.getMiesiacDo()
        );

        textView.setText(info);

        return convertView;
    }
}
