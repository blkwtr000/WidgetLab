package com.example.widgetlab;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 实验 1：ListView + SimpleAdapter。
 * 列表项 = 图片 + 名称；
 * 点击列表项：Toast 显示选中的列表项信息，并发送一条通知
 * （通知小图标为应用图标，标题为列表项内容，内容自拟）。
 */
public class ListViewActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "lab3_list_channel";
    private static final int REQUEST_NOTIFICATION = 1001;
    private static final int NOTIFICATION_ID = 2001;

    private List<Map<String, Object>> data;
    private String[] names;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view);

        createNotificationChannel();
        requestNotificationPermissionIfNeeded();

        List<Animal> animals = AnimalData.all();
        names = new String[animals.size()];
        data = new ArrayList<>();
        for (int i = 0; i < animals.size(); i++) {
            Animal animal = animals.get(i);
            names[i] = animal.getName();
            Map<String, Object> item = new HashMap<>();
            item.put("image", animal.getImageResId());
            item.put("name", animal.getName());
            data.add(item);
        }

        // SimpleAdapter：把 Map 的 key 映射到列表项布局中的控件 id
        String[] from = {"image", "name"};
        int[] to = {R.id.item_image, R.id.item_name};
        SimpleAdapter adapter = new SimpleAdapter(this, data, R.layout.item_animal, from, to);

        ListView listView = findViewById(R.id.list_view);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String name = names[position];
                // 1) Toast 显示选中的列表项信息
                Toast.makeText(ListViewActivity.this,
                        "你选中了第 " + (position + 1) + " 项：" + name,
                        Toast.LENGTH_SHORT).show();
                // 2) 发送通知
                sendNotification(name);
            }
        });
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "实验3 列表点击通知", NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription("点击 ListView 列表项后发送的通知");
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    private void requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, REQUEST_NOTIFICATION);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_NOTIFICATION && grantResults.length > 0
                && grantResults[0] != PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "未授予通知权限，点击列表项只会显示 Toast",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void sendNotification(String title) {
        Intent intent = new Intent(this, ListViewActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                // 通知的 Icon 为应用程序图标
                .setSmallIcon(R.drawable.app_icon)
                .setContentTitle(title)
                .setContentText("已选中「" + title + "」，来自实验3 的 ListView 列表")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent);

        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (manager != null) {
            manager.notify(NOTIFICATION_ID, builder.build());
        }
    }
}