package com.example.widgetlab;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * 实验 5 的 RecyclerView 适配器：ViewHolder 复用 + 数据源变化时局部刷新。
 */
public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder> {

    public interface OnNameClickListener {
        void onNameClick(int position);
    }

    private final List<Animal> data;
    private final OnNameClickListener listener;

    public AnimalAdapter(List<Animal> data, OnNameClickListener listener) {
        this.data = data;
        this.listener = listener;
    }

    /** ViewHolder：缓存列表项中的控件，避免重复 findViewById。 */
    public static class AnimalViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name;
        final TextView index;

        public AnimalViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.rc_image);
            name = itemView.findViewById(R.id.rc_name);
            index = itemView.findViewById(R.id.rc_index);
        }
    }

    @NonNull
    @Override
    public AnimalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_animal_card, parent, false);
        return new AnimalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalViewHolder holder, int position) {
        final Animal animal = data.get(position);
        holder.image.setImageResource(animal.getImageResId());
        holder.name.setText(animal.getName());
        holder.index.setText(String.valueOf(position + 1));

        // 单击显示的名称 → 增加一条记录
        holder.name.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && listener != null) {
                    listener.onNameClick(pos);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }
}