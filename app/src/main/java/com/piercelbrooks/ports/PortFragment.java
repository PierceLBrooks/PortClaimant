
// Author: Pierce Brooks

package com.piercelbrooks.ports;

import android.util.Log;
import android.view.inputmethod.EditorInfo;

import com.piercelbrooks.common.Family;
import com.piercelbrooks.common.Governor;
import com.piercelbrooks.common.Preferences;

import java.util.List;

public class PortFragment extends EditorFragment
{
    private static final String TAG = "PLB-PortFrag";

    public PortFragment()
    {
        super();
    }

    @Override
    public void onExit()
    {
        ((MainActivity)getMunicipality()).showPorts();
    }

    @Override
    public void onSave(String field)
    {
        List<String> ports = getPorts();
        int port = getPort();
        if (field.isEmpty())
        {
            getMunicipality().getOwner().makeToast("Empty port!");
            return;
        }
        if (!field.matches("\\d+"))
        {
            getMunicipality().getOwner().makeToast("Invalid port!");
            return;
        }
        if ((ports.contains(field)) && (ports.indexOf(field) != port))
        {
            getMunicipality().getOwner().makeToast("Duplicate port!");
            return;
        }
        if (port < ports.size())
        {
            ports.set(port, field);
            getPreferences().setPorts(ports);
        }
        ((MainActivity)getMunicipality()).showPorts();
    }

    @Override
    public String getTitle()
    {
        return "PORT";
    }

    @Override
    public String getField()
    {
        String field = "";
        List<String> ports = getPorts();
        int port = getPort();
        if (port < 0)
        {
            return "";
        }
        if (port < ports.size())
        {
            field += ports.get(port);
        }
        else
        {
            field += "0";
        }
        return field;
    }

    @Override
    public int getInputType()
    {
        return EditorInfo.TYPE_CLASS_NUMBER;
    }

    @Override
    public MayoralFamily getMayoralFamily()
    {
        return MayoralFamily.PORT;
    }

    @Override
    public Class<?> getCitizenClass()
    {
        return PortFragment.class;
    }

    public Preferences getPreferences()
    {
        return ((MainApplication)(Governor.getInstance().getCitizen(Family.APPLICATION))).getPreferences();
    }

    public List<String> getPorts()
    {
        return getPreferences().getPorts();
    }

    public int getPort()
    {
        return getPreferences().getPort();
    }
}
