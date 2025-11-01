package com.facebook.distribgw.client.msys;

import com.facebook.distribgw.client.DGWClient;
import com.facebook.jni.HybridData;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.AuthData;
import com.facebook.msys.mci.NetworkSession;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C33311bg;

/* loaded from: classes2.dex */
public final class DgwNetworkSessionPluginImpl {
    public static final C33311bg Companion = new C33311bg();
    public final AtomicBoolean isPluginRegistered;
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("msysdgw-jni");
    }

    public DgwNetworkSessionPluginImpl(DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(scheduledExecutorService, 2);
        this.isPluginRegistered = new AtomicBoolean(false);
        this.mHybridData = initHybrid(dGWClient, scheduledExecutorService);
    }

    public static final native HybridData initHybrid(DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService);

    private final native void registerSessionHybrid(Object obj, String str, boolean z, boolean z2, String str2);

    private final native boolean registerSessionHybridWithAccountSession(Object obj, String str, boolean z, boolean z2, String str2);

    private final native void shutdownConnectionForUserImpl(String str);

    private final native void startConnectionForFbUserImpl(String str, String str2, boolean z, boolean z2, String str3, String str4);

    private final native void startConnectionForIgUserImpl(String str, String str2, boolean z, boolean z2, String str3, String str4);

    private final native void unregisterSessionHybrid(Object obj);

    private final native void unregisterSessionHybridImpl(Object obj, Object obj2);

    public final native int getConnectionState(String str);

    public final boolean registerWithAccountSession(AccountSession accountSession, boolean z, boolean z2, String str) {
        if (this.isPluginRegistered.getAndSet(true)) {
            return true;
        }
        return registerSessionHybridWithAccountSession(accountSession, "", true, true, str);
    }

    public final void startConnectionForFbUser(String str, String str2, boolean z, boolean z2, String str3, String str4) {
        startConnectionForFbUserImpl(str, str2, z, false, str3, str4);
    }

    public final void unregister(NetworkSession networkSession, AuthData authData) {
        if (this.isPluginRegistered.getAndSet(false)) {
            unregisterSessionHybridImpl(networkSession, authData);
        }
    }
}
