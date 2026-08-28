
// Author: Pierce Brooks

package com.piercelbrooks.ports;

import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import android.view.View;
import android.widget.Button;

import com.piercelbrooks.common.BasicApplication;
import com.piercelbrooks.common.BasicListFragment;
import com.piercelbrooks.common.Family;
import com.piercelbrooks.common.Governor;
import com.piercelbrooks.common.Preferences;
import com.piercelbrooks.common.Utilities;

import java.util.List;

public class PortsFragment extends BasicListFragment<MayoralFamily>
{
    private static final String TAG = "PLB-PortsFrag";

    private int selectionIndex;
    private View selection;
    private Button portsExit;
    private Button portsRemove;
    private Button portsAdd;
    private Button portsEdit;

    public PortsFragment()
    {
        super();
        selectionIndex = -1;
        selection = null;
        portsExit = null;
        portsRemove = null;
        portsAdd = null;
        portsEdit = null;
    }

    @Override
    protected boolean itemLabelAffix()
    {
        return true;
    }

    @Override
    protected void itemClick(View view, int position)
    {
        getPreferences().setPort(position);
        if (selection != null)
        {
            selection.setBackground(ContextCompat.getDrawable(getContext(), BasicApplication.getInstance().getEmptyDrawable()));
            selectionIndex = -1;
        }
        selection = view;
        if (selection != null)
        {
            selection.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.outline));
            selectionIndex = position;
        }
    }

    @Override
    protected @IdRes int getItemID()
    {
        return R.id.contact_item_label;
    }

    @Override
    protected @LayoutRes int getItemLayout()
    {
        return R.layout.port_item;
    }

    @Override
    public @LayoutRes int getLayout()
    {
        return R.layout.ports_fragment;
    }

    @Override
    public void createView(@NonNull View view)
    {
        getPreferences().setPort(selectionIndex);

        selection = null;

        portsExit = view.findViewById(R.id. ports_exit);
        portsRemove = view.findViewById(R.id. ports_remove);
        portsAdd = view.findViewById(R.id. ports_add);
        portsEdit = view.findViewById(R.id. ports_edit);

        portsExit.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                ((MainActivity)getMunicipality()).showLaunch();
            }
        });
        portsRemove.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (selectionIndex >= 0)
                {
                    List<String> ports = getPorts();
                    if (selectionIndex < ports.size())
                    {
                        ports.remove(selectionIndex);
                        getPreferences().setPorts(ports);
                    }
                    removeItem(selectionIndex);
                    selectionIndex = -1;
                }
            }
        });
        portsAdd.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                int port = getItemCount()+8080;
                List<String> ports = getPorts();
                while (ports.contains(""+port))
                {
                    ++port;
                }
                ports.add(""+port);
                getPreferences().setPorts(ports);
                addItem(""+port);
            }
        });
        portsEdit.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (selectionIndex < 0)
                {
                    return;
                }
                getPreferences().setPort(selectionIndex);
                ((MainActivity)getMunicipality()).showPort(selectionIndex);
            }
        });

        addItems(getPorts());
    }

    @Override
    public void onBirth()
    {

    }

    @Override
    public void onDeath()
    {

    }

    @Override
    public MayoralFamily getMayoralFamily()
    {
        return MayoralFamily.PORTS;
    }

    @Override
    public Class<?> getCitizenClass()
    {
        return PortsFragment.class;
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
