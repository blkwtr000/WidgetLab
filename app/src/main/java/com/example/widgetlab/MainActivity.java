package com.example.widgetlab;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 实验 3 总入口：五个实验各自的入口按钮。
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bind(R.id.btn_listview, ListViewActivity.class);
        bind(R.id.btn_dialog, CustomDialogActivity.class);
        bind(R.id.btn_menu, MenuActivity.class);
        bind(R.id.btn_actionmode, ActionModeActivity.class);
        bind(R.id.btn_recyclerview, RecyclerViewActivity.class);
    }

    private void bind(int buttonId, final Class<?> target) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, target));
            }
        });
    }
}