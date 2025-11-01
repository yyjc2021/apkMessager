package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import p000X.C48T;
import p000X.InterfaceC89124Do;

@Deprecated
/* loaded from: classes2.dex */
public class NotificationCenter extends NotificationCenterInternal {
    public NotificationCenter() {
        super(false);
    }

    public synchronized void addObserver(C48T c48t, String str, int i, InterfaceC89124Do interfaceC89124Do) {
        super.A01(null, c48t, "MCINetworkAccessTokenInvalidNotification", 1);
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public native void addObserverNative(String str, int i);

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public AccountSession getAccountSession() {
        return null;
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public native NativeHolder initNativeHolder();

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public native void postNotificationNative(String str);

    public synchronized void removeObserver(C48T c48t, String str, InterfaceC89124Do interfaceC89124Do) {
        super.A00(interfaceC89124Do, c48t, str);
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal
    public native void removeObserverNative(String str);
}
