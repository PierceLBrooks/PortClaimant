
// Author: Pierce Brooks

package com.piercelbrooks.ports;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

public class Booter extends BroadcastReceiver
{
    private static final String TAG = "PLB-Booter";

    public Booter()
    {
        super();
    }

    @Override
    public void onReceive(Context context, Intent intent)
    {
        //android.os.Debug.waitForDebugger();
        Intent service = null;
        if (intent == null)
        {
            Log.e(TAG, "Null intent!");
            return;
        }
        String action = intent.getAction();
        if (action == null)
        {
            Log.e(TAG, "Null action!");
            return;
        }
        if ((!action.endsWith(Intent.ACTION_BOOT_COMPLETED)) && (!action.endsWith(Intent.ACTION_REBOOT)) && (!action.endsWith(Intent.ACTION_LOCKED_BOOT_COMPLETED)) && (!action.endsWith("android.intent.action.QUICKBOOT_POWERON")) && (!action.endsWith(BuildConfig.APPLICATION_ID+".BOOT")))
        {
            Log.e(TAG, "Wrong action (\""+action+"\")!");
            return;
        }
        service = new Intent(context, MainService.class);
        try
        {
            if (service != null)
            {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                {
                    context.startForegroundService(service);
                }
                else
                {
                    context.startService(service);
                }
            }
        }
        catch (Exception exception)
        {
            exception.printStackTrace();
        }
    }
}
