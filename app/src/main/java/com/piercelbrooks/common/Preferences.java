
// Author: Pierce Brooks

package com.piercelbrooks.common;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;

import org.json.JSONArray;

import java.util.ArrayList;
import java.util.List;

public class Preferences
{
    private static final String TAG = "PLB-Preferences";
    private static final String PORTS_KEY = "PORTS";
    private static final String PORT_KEY = "PORT";

    private SharedPreferences preferences;

    public Preferences(@NonNull Preferences other)
    {
        preferences = other.getSource();
    }

    public Preferences(@NonNull Context context)
    {
        preferences = context.getSharedPreferences(Constants.TAG, Context.MODE_PRIVATE);
    }

    public boolean reset()
    {
        return preferences.edit().clear().commit();
    }

    public List<String> getPorts()
    {
        ArrayList<String> ports = new ArrayList<String>();
        try
        {
            String preference = preferences.getString(PORTS_KEY, "[]");
            JSONArray json = new JSONArray(preference);
            for (int i = 0; i != json.length(); ++i)
            {
                ports.add(json.getString(i));
            }
        }
        catch (Exception exception)
        {
            exception.printStackTrace();
        }
        return ports;
    }

    public int getPort()
    {
        return preferences.getInt(PORT_KEY, -1);
    }

    public boolean setPorts(List<String> ports)
    {
        String preference = "[]";
        try
        {
            JSONArray json = new JSONArray(ports);
            preference = json.toString();
        }
        catch (Exception exception)
        {
            exception.printStackTrace();
        }
        return preferences.edit().putString(PORTS_KEY, preference).commit();
    }

    public boolean setPort(int port)
    {
        return preferences.edit().putInt(PORT_KEY, port).commit();
    }

    protected SharedPreferences getSource()
    {
        return preferences;
    }
}
