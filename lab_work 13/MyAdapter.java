package com.example.gridview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class MyAdapter extends BaseAdapter {

    Context context;
    String[] items;

    public MyAdapter(Context context, String[] items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.length;
    }

    @Override
    public Object getItem(int position) {
        return items[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView,
                        ViewGroup parent) {

        TextView textView;

        if (convertView == null) {
            textView = new TextView(context);
            textView.setPadding(20, 30, 20, 30);
            textView.setTextSize(20);
            textView.setGravity(17);
        } else {
            textView = (TextView) convertView;
        }

        textView.setText(items[position]);

        return textView;
    }
}