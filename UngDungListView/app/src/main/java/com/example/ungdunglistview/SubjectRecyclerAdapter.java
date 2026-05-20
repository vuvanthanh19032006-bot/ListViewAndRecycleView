package com.example.ungdunglistview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SubjectRecyclerAdapter extends RecyclerView.Adapter<SubjectRecyclerAdapter.SubjectViewHolder> {

    private final ArrayList<String> subjectList;
    private final OnSubjectClickListener listener;

    public interface OnSubjectClickListener {
        void onSubjectClick(String subjectName);
    }

    public SubjectRecyclerAdapter(ArrayList<String> subjectList, OnSubjectClickListener listener) {
        this.subjectList = subjectList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject, parent, false);

        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectViewHolder holder, int position) {
        String subjectName = subjectList.get(position);

        holder.tvIndex.setText(String.valueOf(position + 1));
        holder.tvSubjectName.setText(subjectName);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSubjectClick(subjectName);
            }
        });
    }

    @Override
    public int getItemCount() {
        return subjectList.size();
    }

    static class SubjectViewHolder extends RecyclerView.ViewHolder {

        TextView tvIndex;
        TextView tvSubjectName;

        public SubjectViewHolder(@NonNull View itemView) {
            super(itemView);

            tvIndex = itemView.findViewById(R.id.tvIndex);
            tvSubjectName = itemView.findViewById(R.id.tvSubjectName);
        }
    }
}