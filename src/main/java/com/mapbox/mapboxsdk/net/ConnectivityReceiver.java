package com.mapbox.mapboxsdk.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.mapbox.mapboxsdk.log.Logger;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass000;
import p000X.C0DX;

/* loaded from: classes10.dex */
public class ConnectivityReceiver extends BroadcastReceiver {
    public static ConnectivityReceiver INSTANCE = null;
    public static final String LOG_CONNECTED = "connected - true";
    public static final String LOG_NOT_CONNECTED = "connected - false";
    public static final String TAG = "Mbgl-ConnectivityReceiver";
    public int activationCounter;
    public Boolean connected;
    public Context context;
    public List listeners = AbstractC50863Ofy.A16();

    public ConnectivityReceiver(Context context) {
        this.context = context;
    }

    public static synchronized ConnectivityReceiver instance(Context context) {
        if (INSTANCE == null) {
            ConnectivityReceiver connectivityReceiver = new ConnectivityReceiver(context.getApplicationContext());
            INSTANCE = connectivityReceiver;
            connectivityReceiver.addListener(new NativeConnectivityListener());
        }
        return INSTANCE;
    }

    private boolean isNetworkActive() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.context.getSystemService(AnonymousClass000.A00(67))).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private void notifyListeners(boolean z) {
        Logger.m435v(TAG, z ? LOG_CONNECTED : LOG_NOT_CONNECTED);
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ConnectivityListener) it.next()).onNetworkStateChanged(z);
        }
    }

    public void activate() {
        if (this.activationCounter == 0) {
            this.context.registerReceiver(this, new IntentFilter(AnonymousClass000.A00(24)));
        }
        this.activationCounter++;
    }

    public void addListener(ConnectivityListener connectivityListener) {
        this.listeners.add(connectivityListener);
    }

    public void deactivate() {
        int i = this.activationCounter - 1;
        this.activationCounter = i;
        if (i == 0) {
            this.context.unregisterReceiver(INSTANCE);
        }
    }

    public boolean isConnected() {
        Boolean bool = this.connected;
        return bool != null ? bool.booleanValue() : isNetworkActive();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-1216919898);
        if (this.connected != null) {
            i = -1183049179;
        } else {
            notifyListeners(isNetworkActive());
            i = 183214010;
        }
        C0DX.A0D(i, iA01, intent);
    }

    public void removeListener(ConnectivityListener connectivityListener) {
        this.listeners.remove(connectivityListener);
    }

    public void setConnected(Boolean bool) {
        this.connected = bool;
        notifyListeners(bool != null ? bool.booleanValue() : isNetworkActive());
    }
}
