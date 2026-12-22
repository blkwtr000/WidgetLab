package com.example.widgetlab;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * 实验 5：使用 RecyclerView + Adapter + ViewHolder 实现列表视图效果。
 * 列表项包含图片与名称（实验 1 的原动物图片资源）；
 * 单击名称后增加一条记录，列表立即更新。
 */
public class RecyclerViewActivity extends AppCompatActivity {

    private final List<Animal> data = new ArrayList<>();
    private AnimalAdapter adapter;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        data.addAll(AnimalData.all());
        adapter = new AnimalAdapter(data, new AnimalAdapter.OnNameClickListener() {
            @Override
            public void onNameClick(int position) {
                addRecord(position);
            }
        });

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    /** 单击名称：在列表末尾增加一条同类型的记录，并立即刷新列表。 */
    private void addRecord(int position) {
        Animal source = data.get(position);
        data.add(new Animal(source.getName(), source.getImageResId()));
        adapter.notifyItemInserted(data.size() - 1);
        recyclerView.scrollToPosition(data.size() - 1);
    }
}