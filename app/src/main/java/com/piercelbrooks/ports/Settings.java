
// Author: Piece Brooks

package com.piercelbrooks.ports;

import android.content.SharedPreferences;
import android.util.Log;

import com.piercelbrooks.common.Constants;
import com.piercelbrooks.common.Family;
import com.piercelbrooks.common.Governor;
import com.piercelbrooks.common.Preferences;
import com.piercelbrooks.common.Utilities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Settings extends Preferences
{
    public enum Setting
    {
        UNKNOWN
    }

    private static final String TAG = "PLB-Settings";

    public Settings()
    {
        super(((MainApplication)(Governor.getInstance().getCitizen(Family.APPLICATION))).getPreferences());
    }

    public List<String> getSettingSerialization(Setting setting)
    {
        if (setting == null)
        {
            return null;
        }
        List<String> serialization = null;
        switch (setting)
        {
            case UNKNOWN:
                serialization = Utilities.toString(setting.name());
                break;
        }
        if (serialization != null)
        {
            serialization.add(0, "{");
            serialization.add(0, setting.name());
            serialization.add(" ");
            serialization.add("}");
        }
        return serialization;
    }
}
