package com.example.widgetlab;

import java.util.ArrayList;
import java.util.List;

/**
 * 实验 1 / 实验 5 使用的原始动物图片资源（QQ 群附件资源）。
 */
public final class AnimalData {

    private AnimalData() {
    }

    public static List<Animal> all() {
        List<Animal> list = new ArrayList<>();
        list.add(new Animal("猫", R.drawable.cat));
        list.add(new Animal("狗", R.drawable.dog));
        list.add(new Animal("大象", R.drawable.elephant));
        list.add(new Animal("狮子", R.drawable.lion));
        list.add(new Animal("猴子", R.drawable.monkey));
        list.add(new Animal("老虎", R.drawable.tiger));
        return list;
    }
}