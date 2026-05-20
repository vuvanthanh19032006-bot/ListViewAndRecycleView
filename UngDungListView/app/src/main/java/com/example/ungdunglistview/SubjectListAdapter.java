package com.example.ungdunglistview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class SubjectListAdapter extends BaseAdapter {

    private final Context context;
    private final ArrayList<String> subjectList;

    public SubjectListAdapter(Context context, ArrayList<String> subjectList) {
        this.context = context;
        this.subjectList = subjectList;
    }

    @Override
    public int getCount() {
        return subjectList.size();
    }

    @Override
    public Object getItem(int position) {
        return subjectList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        TextView tvIndex;
        TextView tvSubjectName;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_subject, parent, false);

            holder = new ViewHolder();
            holder.tvIndex = convertView.findViewById(R.id.tvIndex);
            holder.tvSubjectName = convertView.findViewById(R.id.tvSubjectName);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.tvIndex.setText(String.valueOf(position + 1));
        holder.tvSubjectName.setText(subjectList.get(position));

        return convertView;
    }
}