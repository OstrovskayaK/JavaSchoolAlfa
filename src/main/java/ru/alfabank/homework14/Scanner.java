package ru.alfabank.homework14;

import java.lang.reflect.Field;

public class Scanner {
    public static void scan(Object object) {
        Class<?> c = object.getClass();
    }

    private SerialJavaObject c;
    Field[] fields = c.getFields();
}
