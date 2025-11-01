package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import p000X.C1US;

/* loaded from: classes2.dex */
public class AppStateHandler {
    public final NativeHolder mNativeHolder;

    static {
        C1US.A00();
    }

    public AppStateHandler(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native NativeHolder initNativeHolder();

    private native void notifyAppEnterBackgroundNative(NotificationCenter notificationCenter);

    private native void notifyAppEnterForegroundNative(NotificationCenter notificationCenter);

    private native void setDisableAppStatePersistenceNative(boolean z);

    private native void setRegularAppStateUpdateNative(boolean z);

    public void notifyAppEnterBackground(NotificationCenter notificationCenter) {
        notifyAppEnterBackgroundNative(notificationCenter);
    }

    public void notifyAppEnterForeground(NotificationCenter notificationCenter) {
        notifyAppEnterForegroundNative(notificationCenter);
    }

    public void setDisableAppStatePersistence(boolean z) {
        setDisableAppStatePersistenceNative(z);
    }

    public void setRegularAppStateUpdate(boolean z) {
        setRegularAppStateUpdateNative(z);
    }

    public AppStateHandler() {
        this.mNativeHolder = initNativeHolder();
    }
}
