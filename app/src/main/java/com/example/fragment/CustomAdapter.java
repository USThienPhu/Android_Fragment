package com.example.fragment;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Interpolator;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class CustomAdapter extends ArrayAdapter<Employee> {
    Context context;

    ArrayList<Employee> _emList;
    private int selectedPosition = -1;

    public CustomAdapter (Context context, ArrayList<Employee> emList)
    {
        super(context, R.layout.listview_row, emList);
        this.context = context;
        this._emList  = emList;
    }

    public void setSelectedPosition(int position) {
        selectedPosition = position;
        notifyDataSetChanged();
    }

    public Employee getEmployee(int position)
    {
        return _emList.get(position);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        Employee employee = getEmployee(position);

        if (convertView == null) {
            LayoutInflater inflater = ((Activity) context).getLayoutInflater();
            convertView = inflater.inflate(R.layout.listview_row, parent, false);

            holder = new ViewHolder();
            holder.rowContainer = convertView.findViewById(R.id.row_container);
            holder.avatar = convertView.findViewById(R.id.avatar);
            holder.identify = convertView.findViewById(R.id.identify);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.identify.setText(employee.getids());
        holder.avatar.setImageResource(employee.getAva());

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