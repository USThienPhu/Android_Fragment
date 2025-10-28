package com.example.fragment;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomAdapter extends ArrayAdapter<String> {
    Context context;
    Integer[] ava;
    String[] id;
    private int selectedPosition = -1;

    public CustomAdapter (Context context, Integer[] ava, String[] id)
    {
        super(context, R.layout.listview_row, id);
        this.context = context;
        this.ava = ava;
        this.id = id;
    }

    public void setSelectedPosition(int position) {
        selectedPosition = position;
        notifyDataSetChanged();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            LayoutInflater inflater = ((Activity) context).getLayoutInflater();
            convertView = inflater.inflate(R.layout.listview_row, parent, false);

            holder = new ViewHolder();
            holder.rowContainer = convertView.findViewById(R.id.row_container); // Root layout
            holder.avatar = convertView.findViewById(R.id.avatar);
            holder.identify = convertView.findViewById(R.id.identify);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.identify.setText(id[position]);
        holder.avatar.setImageResource(ava[position]);

        if (position == selectedPosition) {
            holder.rowContainer.setBackground(createStripeDrawable());
            holder.identify.setTextColor(Color.parseColor("#1976D2"));
        } else {
            holder.rowContainer.setBackgroundColor(Color.TRANSPARENT);
            holder.identify.setTextColor(Color.BLACK);
        }

        return convertView;
    }

    private GradientDrawable createStripeDrawable() {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.parseColor("#E3F2FD"));
        drawable.setStroke(3, Color.parseColor("#2196F3"));
        drawable.setCornerRadius(8);
        return drawable;
    }

    static class ViewHolder {
        View rowContainer;
        ImageView avatar;
        TextView identify;
    }
}