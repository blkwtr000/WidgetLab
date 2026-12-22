package com.example.widgetlab;

/**
 * 动物条目：名称 + 图片资源 id（实验 1 的列表、实验 5 的 RecyclerView 共用）。
 */
public class Animal {

    private final String name;
    private final int imageResId;

    public Animal(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }
}