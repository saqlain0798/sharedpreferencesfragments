package com.example.sharedpreferences;

import static kotlin.text.ScreenFloatValueRegEx.value;

import android.content.Context;
import android.content.SharedPreferences;

public class sharedpreferenceshelper
import android.content.Context;
import android.content.SharedPreferences;
public class SharedPreferencesHelper {
    private static final String PREF_NAME = "UserPreferences";
    private static SharedPreferencesHelper instance;
    private static SharedPreferences sharedPreferences;

    private SharedPreferencesHelper(Context context) {
        sharedPreferences = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized Object getInstance(Context context) {
        if (instance == null) {
            instance = new SharedPreferencesHelper(context);
        }
        return instance;

        void saveString String key;
        Object String;
        key, String value){
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(key, value);
            editor.apply();
        }
        String getString key, String boolean defaultValue defaultValue){
            return sharedPreferences.getString(key, defaultValue);
        }
        public void saveBoolean (String key),boolean value){
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean(key, value);
            editor.apply();
        }
        boolean getBoolean (String key,){
            return sharedPreferences.getBoolean(key, defaultValue);
        }
        void clearAll () {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear();
            editor.apply();
        }
    }

    public String getString(String keyUsername, String notSet) {
    }
}
