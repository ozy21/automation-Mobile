package com.tring.utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.Map;

public class TestDataReader {
    public static Map<String, String> readJsonAsMap(String resourcePath) {
        try (InputStreamReader reader = new InputStreamReader(
                TestDataReader.class.getClassLoader().getResourceAsStream(resourcePath))) {
            Type type = new TypeToken<Map<String, String>>() {}.getType();
            return new Gson().fromJson(reader, type);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read test data: " + resourcePath, e);
        }
    }
}
