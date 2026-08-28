
// Author: Pierce Brooks

package com.piercelbrooks.ports;

import androidx.annotation.NonNull;
import android.view.inputmethod.EditorInfo;

public class PasswordFragment extends GateFragment
{
    private static final String TAG = "PLB-PassFrag";

    public PasswordFragment()
    {
        super();
    }

    @Override
    public void onExit()
    {

    }

    @Override
    public boolean onEnter(String field)
    {
        return true;
    }

    @Override
    public String getTitle()
    {
        return "PASSWORD";
    }

    @Override
    public String getField()
    {
        return "";
    }

    @Override
    public int getInputType()
    {
        return EditorInfo.TYPE_TEXT_VARIATION_PASSWORD;
    }

    @Override
    public MayoralFamily getMayoralFamily()
    {
        return MayoralFamily.PASSWORD;
    }

    @Override
    public Class<?> getCitizenClass()
    {
        return PasswordFragment.class;
    }

    @Override
    public String getMessage()
    {
        return "Incorrect password!";
    }
}
