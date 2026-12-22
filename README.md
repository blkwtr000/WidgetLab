# 实验3 Android界面组件（WidgetLab）

移动软件开发课程 **实验3：Android界面组件** 的完整实现。工程为 Android 原生 Java 项目，一个 App 内含五个实验入口，逐一对应实验指导书的五个实验点。

## 一、实验点与实现对照

| 实验点 | 入口 | 实现文件 | 关键做法 |
| --- | --- | --- | --- |
| 1. ListView 的用法 | 首页「1. ListView + SimpleAdapter」 | `ListViewActivity.java`、`item_animal.xml` | `SimpleAdapter`（`from={"image","name"}` → `to={R.id.item_image,R.id.item_name}`）；点击项先 `Toast` 显示"你选中了第 N 项：名称"，再发送通知：小图标为应用图标 `R.drawable.app_icon`、标题为列表项内容、内容自拟 |
| 2. 创建自定义布局的 AlertDialog | 首页「2. 自定义布局 AlertDialog」 | `CustomDialogActivity.java`、`dialog_login.xml` | `AlertDialog.Builder(this).setTitle("ANDROID APP").setView(自定义布局).create()`，布局含 Username / Password 输入框与 Cancel / Sign in 按钮 |
| 3. 使用 XML 定义菜单 | 首页「3. XML 定义菜单」 | `MenuActivity.java`、`res/menu/main_menu.xml` | 右上角菜单：*字体大小*（小 10sp / 中 16sp / 大 20sp 子菜单）、*普通菜单项*（点击弹 Toast）、*字体颜色*（红 / 黑子菜单） |
| 4. ActionMode 上下文菜单 | 首页「4. ActionMode 上下文菜单」 | `ActionModeActivity.java`、`res/menu/action_mode.xml` | ListView + `startSupportActionMode`，长按列表项进入上下文操作模式，标题显示"已选择：xx"，菜单可删除 / 分享 |
| 5. RecyclerView 列表视图 | 首页「5. RecyclerView 列表」 | `RecyclerViewActivity.java`、`AnimalAdapter.java`、`item_animal_card.xml` | `RecyclerView` + `LinearLayoutManager` + 自定义 `Adapter` + 静态内部类 `ViewHolder`；单击名称在末尾追加一条记录并 `notifyItemInserted` 局部刷新 |

图片资源使用实验 1 的原始动物图片（QQ 群附件资源），共 6 张：猫、狗、大象、狮子、猴子、老虎，位于 `app/src/main/res/drawable/`。应用图标（`app_icon.png`）与通知小图标共用同一张图片，满足"通知的 Icon 为应用程序图标"的要求。

## 二、目录结构

```
WidgetLab/
├── build.gradle                    # 根构建脚本（AGP 8.7.2）
├── settings.gradle
├── gradle.properties
├── gradlew / gradlew.bat           # Gradle 8.9 wrapper
├── gradle/wrapper/
└── app/
    ├── build.gradle
    └── src/main/
        ├── AndroidManifest.xml     # 5 个 Activity + POST_NOTIFICATIONS 权限
        ├── java/com/example/widgetlab/
        │   ├── MainActivity.java           # 实验总入口（5 个按钮）
        │   ├── ListViewActivity.java       # 实验 1
        │   ├── CustomDialogActivity.java   # 实验 2
        │   ├── MenuActivity.java           # 实验 3
        │   ├── ActionModeActivity.java     # 实验 4
        │   ├── RecyclerViewActivity.java    # 实验 5
        │   ├── AnimalAdapter.java          # 实验 5 的 Adapter + ViewHolder
        │   ├── Animal.java / AnimalData.java  # 数据模型与 6 张图片数据
        └── res/
            ├── layout/   activity_main、activity_list_view、item_animal、activity_dialog、
            │             dialog_login、activity_menu、activity_action_mode、item_action、
            │             activity_recycler_view、item_animal_card
            ├── menu/     main_menu.xml（实验 3）、action_mode.xml（实验 4）
            ├── drawable/ 6 张动物图片、app_icon.png、bg_card.xml
            └── values/   strings.xml、themes.xml
```

## 三、构建与运行

环境：JDK 17+、Android SDK Platform 35、Build-Tools 35.0.0。工程 `compileSdk 35`、`minSdk 24`、`targetSdk 35`，AGP 8.7.2 + Gradle 8.9。

方式一（Android Studio）：`File → Open` 选择本工程根目录，等待 Gradle 同步完成后直接 Run。

方式二（命令行）：

```bash
# Windows
gradlew.bat assembleDebug
# macOS / Linux
./gradlew assembleDebug
```

产物：`app/build/outputs/apk/debug/app-debug.apk`，可 `adb install` 侧载。

方式三（直接安装，免构建）：下载 Release 中的 debug APK —— [app-debug.apk v1.0](https://github.com/blkwtr000/WidgetLab/releases/download/v1.0/app-debug.apk)，手机点击安装（需允许"未知来源"），或 `adb install app-debug.apk`。Release 页：https://github.com/blkwtr000/WidgetLab/releases/tag/v1.0

## 四、验收要点

1. 打开 App 后是五个入口按钮，逐个进入即可看到对应实验效果。
2. 实验 1 点击任一项：屏幕底部弹出 Toast，同时通知栏出现一条通知（Android 13 及以上首次点击会弹出通知权限申请，需允许）。
3. 实验 2 点击按钮弹出 `ANDROID APP` 标题的登录框，输入用户名密码后点 Sign in 有 Toast 反馈，Cancel 关闭对话框。
4. 实验 3 点击右上角"⋮"菜单，切换字体大小与字体颜色，测试文本随之变化；点"普通菜单项"弹 Toast。
5. 实验 4 长按列表项进入上下文操作模式，顶部出现操作菜单，可删除或分享。
6. 实验 5 单击任一条目的名称，列表末尾立即新增一条同类记录；上下滚动、连续点击不同条目均无错位。

## 五、验证说明

- 本仓库版本已在本地（Windows + JDK 21 + Android SDK 35 + Gradle 8.9）执行 `assembleDebug` 构建成功，生成 `app-debug.apk`（约 5.8 MB），并已用 `aapt dump badging` 核对包名 `com.example.widgetlab`、启动 Activity 与 `POST_NOTIFICATIONS` 权限。
- 构建环境未安装模拟器/未连接真机，因此界面效果需在设备或模拟器上运行后查看；代码逻辑按上述验收要点逐一实现，README 不提供未经设备验证的运行截图。