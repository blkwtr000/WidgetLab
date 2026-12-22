package com.example.widgetlab;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;

import java.util.ArrayList;
import java.util.List;

/**
 * 实验 4：为 ListView 的 List Item 创建上下文操作模式（ActionMode）的上下文菜单。
 * 长按列表项进入 ActionMode，可在菜单中删除该项、分享或取消。
 */
public class ActionModeActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayAdapter<String> adapter;
    private final List<String> items = new ArrayList<>();
    private ActionMode actionMode;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_action_mode);

        String[] preset = {"猫", "狗", "大象", "狮子", "猴子", "老虎"};
        for (String s : preset) {
            items.add(s);
        }

        listView = findViewById(R.id.action_list);
        adapter = new ArrayAdapter<>(this, R.layout.item_action, R.id.item_action_text, items);
        listView.setAdapter(adapter);

        // 长按进入上下文操作模式
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                selectedPosition = position;
                if (actionMode != null) {
                    return false;
                }
                actionMode = startSupportActionMode(actionModeCallback);
                if (actionMode != null) {
                    actionMode.setTitle("已选择：" + items.get(position));
                }
                view.setSelected(true);
                return true;
            }
        });

        // 普通点击退出 ActionMode
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (actionMode != null) {
                    actionMode.finish();
                }
                Toast.makeText(ActionModeActivity.this,
                        "点击：" + items.get(position), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private final ActionMode.Callback actionModeCallback = new ActionMode.Callback() {
        @Override
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            mode.getMenuInflater().inflate(R.menu.action_mode, menu);
            return true;
        }

        @Override
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            return false;
        }

        @Override
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            int id = item.getItemId();
            if (id == R.id.action_delete) {
                if (selectedPosition >= 0 && selectedPosition < items.size()) {
                    String removed = items.remove(selectedPosition);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(ActionModeActivity.this,
                            "已删除：" + removed, Toast.LENGTH_SHORT).show();
                }
                mode.finish();
                return true;
            } else if (id == R.id.action_share) {
                Toast.makeText(ActionModeActivity.this,
                        "分享：" + (selectedPosition >= 0 ? items.get(selectedPosition) : ""),
                        Toast.LENGTH_SHORT).show();
                mode.finish();
                return true;
            }
            return false;
        }

        @Override
        public void onDestroyActionMode(ActionMode mode) {
            actionMode = null;
            selectedPosition = -1;
        }
    };
}