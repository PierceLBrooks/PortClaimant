
// Author: Pierce Brooks

package com.piercelbrooks.ports;

import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.util.Log;

import com.piercelbrooks.common.BasicServiceActivity;
import com.piercelbrooks.common.BasicServiceConnector;
import com.piercelbrooks.common.Mayor;

public class MainActivity extends BasicServiceActivity<MayoralFamily, MainService> {
    public class MainServiceConnector extends BasicServiceConnector<MayoralFamily, MainService> {
        public MainServiceConnector(MainActivity activity) {
            super(activity);
        }

        @Override
        public Class<?> getServiceClass() {
            return MainService.class;
        }
    }

    private static final String TAG = "PLB-MainAct";
    
    @Override
    protected void create() {

    }

    @Override
    protected void destroy() {

    }

    @Override
    protected void start() {

    }

    @Override
    protected void stop() {

    }

    @Override
    protected void resume() {
        beginService();
        showLaunch();
    }

    @Override
    protected void pause() {
        //Log.d(TAG, "endService = "+endService());
    }

    @Override
    protected @IdRes int getFragmentSlot() {
        return R.id.fragment_slot;
    }

    @Override
    public @LayoutRes int getLayout() {
        return R.layout.activity_main;
    }

    @Override
    public Class<?> getCitizenClass() {
        return MainActivity.class;
    }

    @Override
    public <T extends Fragment & Mayor<MayoralFamily>> boolean getIsTemporary(@Nullable T fragment) {
        if (fragment != null) {
            if (fragment instanceof GateFragment) {
                return true;
            }
        }
        return false;
    }

    @Override
    public <T extends Fragment & Mayor<MayoralFamily>> void preShow(@Nullable T fragment) {

    }

    @Override
    public <T extends Fragment & Mayor<MayoralFamily>> void onShow(@Nullable T fragment) {

    }

    @Override
    public <T extends Fragment & Mayor<MayoralFamily>> T getNewMayor(@Nullable MayoralFamily mayoralFamily) {
        T mayor = null;
        if (mayoralFamily == null) {
            return mayor;
        }
        switch (mayoralFamily) {
            case PORTS:
                mayor = (T)(new PortsFragment());
                break;
            case PORT:
                mayor = (T)(new PortFragment());
                break;
            case SETTINGS:
                mayor = (T)(new SettingsFragment());
                break;
            case LAUNCH:
                mayor = (T)(new LaunchFragment());
                break;
            case PASSWORD:
                mayor = (T)(new PasswordFragment());
                break;
        }
        return mayor;
    }

    @Override
    protected BasicServiceConnector<MayoralFamily, MainService> getConnector(BasicServiceActivity<MayoralFamily, MainService> activity) {
        return new MainServiceConnector(this);
    }

    @Override
    public Class<?> getServiceClass() {
        return MainService.class;
    }

    public void showLaunch() {
        LaunchFragment fragment = new LaunchFragment();
        show(fragment);
    }

    public void showSettings() {
        SettingsFragment fragment = new SettingsFragment();
        show(fragment);
    }

    public void showPorts() {
        PortsFragment fragment = new PortsFragment();
        show(fragment);
    }

    public void showPort(int port) {
        PortFragment fragment = new PortFragment();
        show(fragment);
    }

    public boolean show(@Nullable MayoralFamily mayoralFamily) {
        return show(getNewMayor(mayoralFamily));
    }
}
