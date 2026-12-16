package com.mu.gridviewexample;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

public class ImageAdapter extends BaseAdapter {
    private final Context context;

    private final int[] flags = {
            R.drawable.india,
            R.drawable.afghanistan,
            R.drawable.australia,
            R.drawable.fiji,
            R.drawable.canada,
            R.drawable.iceland,
            R.drawable.israel,
            R.drawable.japan,
            R.drawable.new_zealand
    };

    private final String[] countries = {
            "India", "Afghanistan", "Australia", "Fiji",
            "Canada", "Iceland", "Israel", "Japan", "New Zealand"
    };

    public ImageAdapter(Context context) {
        this.context = context;
    }

    @Override
    public int getCount() {
        return flags.length;
    }

    @Override
    public Object getItem(int position) {
        return countries[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;

        if (convertView instanceof ImageView) {
            imageView = (ImageView) convertView;
        } else {
            imageView = new ImageView(context);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    dpToPx(116)
            ));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setPadding(dpToPx(2), dpToPx(2), dpToPx(2), dpToPx(2));
            imageView.setAdjustViewBounds(false);
            imageView.setBackgroundColor(0xFFFFFFFF);
        }

        imageView.setImageResource(flags[position]);
        imageView.setContentDescription(countries[position] + " flag");
        return imageView;
    }

    private int dpToPx(int dp) {
        return Math.round(dp * context.getResources().getDisplayMetrics().density);
    }
}
