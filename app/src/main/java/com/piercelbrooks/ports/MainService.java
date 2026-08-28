
// Author: Pierce Brooks

package com.piercelbrooks.ports;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;

import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import com.piercelbrooks.common.BasicService;
import com.piercelbrooks.common.BasicServiceBinder;
import com.piercelbrooks.common.Family;
import com.piercelbrooks.common.Governor;
import com.piercelbrooks.common.Preferences;
import com.piercelbrooks.common.Utilities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import fi.iki.elonen.NanoHTTPD;

public class MainService extends BasicService<MainService>
{
    public class MainServiceBinder extends BasicServiceBinder<MainService>
    {
        public MainServiceBinder(MainService service)
        {
            super(service);
        }

        @Override
        public Class<?> getServiceClass()
        {
            return MainService.class;
        }
    }

    private static final String TAG = "PLB-MainServe";
    private static final String KILL = "com.piercelbrooks.ports.KILL";
    private static final int KILL_CODE = 2;
    private static final int NOTIFICATION_CODE = 1;

    private HashMap<Integer, NanoHTTPD> sockets;
    private BroadcastReceiver ipc;

    public MainService()
    {
        super();
        sockets = new HashMap<Integer, NanoHTTPD>();
        ipc = null;
    }

    @Override
    protected void create()
    {
        Intent registration = null;
        IntentFilter filter = new IntentFilter();
        filter.addCategory(Intent.CATEGORY_DEFAULT);
        filter.addAction(BuildConfig.APPLICATION_ID+".IPC");
        (new AsyncTask<Void, Void, Void>()
        {
            @Override
            protected Void doInBackground(Void... voids)
            {
                while (true)
                {
                    Iterator<Map.Entry<Integer, NanoHTTPD>> entries = sockets.entrySet().iterator();
                    List<String> ports = getPorts();
                    for (int i = 0; i != ports.size(); ++i)
                    {
                        try
                        {
                            int port = Integer.parseInt(ports.get(i));
                            if (!sockets.containsKey(port))
                            {
                                NanoHTTPD socket = new NanoHTTPD(port){};
                                socket.start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
                                sockets.put(port, socket);
                            }
                        }
                        catch (Exception exception)
                        {
                            exception.printStackTrace();
                        }
                    }
                    while (entries.hasNext())
                    {
                        Integer key = entries.next().getKey();
                        if (!ports.contains(key.toString()))
                        {
                            sockets.get(key).stop();
                            sockets.remove(key);
                            break;
                        }
                    }
                    Utilities.sleep(1000);
                }
                //return null;
            }
        }).execute();
        if (ipc != null)
        {
            return;
        }
        ipc = new BroadcastReceiver()
        {
            @Override
            public void onReceive(Context context, Intent intent)
            {
                try
                {
                    int port = Integer.parseInt(intent.getExtras().get("port").toString());
                    List<String> ports = getPorts();
                    Log.v(TAG, ""+port);
                    if (!ports.contains(""+port))
                    {
                        ports.add(""+port);
                    }
                    else
                    {
                        ports.remove(""+port);
                    }
                    getPreferences().setPorts(ports);
                }
                catch (Exception exception)
                {
                    exception.printStackTrace();
                }
            }
        };
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
        {
            registration = ContextCompat.registerReceiver(getApplicationContext(), ipc, filter, ContextCompat.RECEIVER_EXPORTED);
        }
        else
        {
            registration = getApplicationContext().registerReceiver(ipc, filter);
        }
    }

    @Override
    protected void destroy()
    {
        if (ipc != null)
        {
            unregisterReceiver(ipc);
            ipc = null;
        }
        //((MainApplication)getApplication()).getActivity().finish();
    }

    @Override
    public Class<?> getServiceClass()
    {
        return MainService.class;
    }

    @Override
    protected Class<?> getActivityClass()
    {
        return MainActivity.class;
    }

    @Override
    protected BasicServiceBinder<MainService> getBinder(MainService service)
    {
        return new MainServiceBinder(service);
    }

    @Override
    protected String getName()
    {
        return TAG;
    }

    @Override
    protected Integer getNotification()
    {
        return getNotificationCode();
    }

    @Override
    protected List<NotificationCompat.Action> getNotificationActions()
    {
        ArrayList<NotificationCompat.Action> actions = new ArrayList<>();
        PendingIntent action = PendingIntent.getBroadcast(getContext(), getKillCode(), (new Intent(getKill())).addCategory(Intent.CATEGORY_DEFAULT), PendingIntent.FLAG_IMMUTABLE);
        actions.add(new NotificationCompat.Action(R.drawable.empty, "KILL", action));
        return actions;
    }

    @Override
    public String getDescription()
    {
        return TAG;
    }

    public static String getKill()
    {
        return KILL;
    }

    public static int getKillCode()
    {
        return KILL_CODE;
    }

    public static int getNotificationCode()
    {
        return NOTIFICATION_CODE;
    }

    public Preferences getPreferences()
    {
        return ((MainApplication)(Governor.getInstance().getCitizen(Family.APPLICATION))).getPreferences();
    }

    public List<String> getPorts()
    {
        return getPreferences().getPorts();
    }
}
