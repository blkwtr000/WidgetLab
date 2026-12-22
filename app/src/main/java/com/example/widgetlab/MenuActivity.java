package com.example.widgetlab;

import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 实验 3：使用 XML 定义菜单（res/menu/main_menu.xml，位于右上角）。
 * 字体大小：小 10 号 / 中 16 号 / 大 20 号；
 * 普通菜单项：点击后弹出 Toast；
 * 字体颜色：红色 / 黑色。
 */
public class MenuActivity extends AppCompatActivity {

    private TextView testText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        testText = findViewById(R.id.tv_test);
        testText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.font_small) {
            testText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10);
            return true;
        } else if (id == R.id.font_medium) {
            testText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            return true;
        } else if (id == R.id.font_large) {
            testText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            return true;
        } else if (id == R.id.menu_toast) {
            Toast.makeText(this, "普通菜单项被点击了", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.color_red) {
            testText.setTextColor(Color.RED);
            return true;
        } else if (id == R.id.color_black) {
            testText.setTextColor(Color.BLACK);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}