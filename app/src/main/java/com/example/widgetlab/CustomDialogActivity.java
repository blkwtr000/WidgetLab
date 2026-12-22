package com.example.widgetlab;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 实验 2：创建自定义布局的 AlertDialog。
 * 布局含 Username / Password 两个输入框与 Cancel / Sign in 两个按钮，
 * 通过 AlertDialog.Builder.setView() 把布局添加到对话框。
 */
public class CustomDialogActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dialog);

        findViewById(R.id.btn_show_dialog).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLoginDialog();
            }
        });
    }

    private void showLoginDialog() {
        View content = getLayoutInflater().inflate(R.layout.dialog_login, null);

        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_title)
                // 自定义布局加入 AlertDialog
                .setView(content)
                .create();

        final EditText username = content.findViewById(R.id.et_username);
        final EditText password = content.findViewById(R.id.et_password);
        Button cancel = content.findViewById(R.id.btn_cancel);
        Button signIn = content.findViewById(R.id.btn_sign_in);

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(CustomDialogActivity.this, "已取消登录", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        signIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = username.getText().toString().trim();
                String pwd = password.getText().toString();
                if (TextUtils.isEmpty(name) || TextUtils.isEmpty(pwd)) {
                    Toast.makeText(CustomDialogActivity.this,
                            "用户名和密码不能为空", Toast.LENGTH_SHORT).show();
                    return;
                }
                Toast.makeText(CustomDialogActivity.this,
                        "登录成功：" + name + "（密码长度 " + pwd.length() + "）",
                        Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        dialog.show();
    }
}