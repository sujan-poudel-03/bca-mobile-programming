package com.example.bca_2080.lab;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bca_2080.R;

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.TopicViewHolder> {

    public interface OnTopicClickListener {
        void onTopicClick(String topic, int position);
    }

    private final String[] items;
    private final OnTopicClickListener listener;

    public TopicAdapter(String[] items, OnTopicClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TopicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_topic_row, parent, false);
        return new TopicViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TopicViewHolder holder, int position) {
        String topic = items[position];
        holder.tvItemTitle.setText(topic);
        holder.tvItemSubtitle.setText("Position #" + (position + 1));
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTopicClick(topic, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.length;
    }

    static class TopicViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemTitle;
        TextView tvItemSubtitle;

        TopicViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemTitle = itemView.findViewById(R.id.tvItemTitle);
            tvItemSubtitle = itemView.findViewById(R.id.tvItemSubtitle);
        }
    }
}