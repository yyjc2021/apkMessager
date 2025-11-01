package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import p000X.C30861Py;
import p000X.C41651s1;
import p000X.InterfaceC75893dr;
import p000X.InterfaceC872544b;

/* loaded from: classes2.dex */
public class AccountSession implements InterfaceC872544b {
    public final NativeHolder mNativeHolder;
    public InterfaceC75893dr mNotificationCenterCallbackManager;
    public Long mSessionedExecutionKey = null;
    public SessionedNotificationCenter mSessionedNotificationCenter;

    static {
        C30861Py.A00();
    }

    public AccountSession(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static native AccountSession createWithAuthData(AuthData authData, int i);

    private native long getSessionedExecutionKeyNative();

    private native SessionedNotificationCenter getSessionedNotificationCenterNative();

    private native boolean nativeEquals(Object obj);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccountSession)) {
            return false;
        }
        return nativeEquals(obj);
    }

    public native AuthData getAuthData();

    public synchronized InterfaceC75893dr getNotificationCenterCallbackManager() {
        InterfaceC75893dr c41651s1;
        c41651s1 = this.mNotificationCenterCallbackManager;
        if (c41651s1 == null) {
            c41651s1 = new C41651s1(getSessionedNotificationCenter());
            this.mNotificationCenterCallbackManager = c41651s1;
        }
        return c41651s1;
    }

    public synchronized long getSessionedExecutionKey() {
        Long lValueOf;
        lValueOf = this.mSessionedExecutionKey;
        if (lValueOf == null) {
            lValueOf = Long.valueOf(getSessionedExecutionKeyNative());
            this.mSessionedExecutionKey = lValueOf;
        }
        return lValueOf.longValue();
    }

    public synchronized SessionedNotificationCenter getSessionedNotificationCenter() {
        SessionedNotificationCenter sessionedNotificationCenterNative;
        sessionedNotificationCenterNative = this.mSessionedNotificationCenter;
        if (sessionedNotificationCenterNative == null) {
            sessionedNotificationCenterNative = getSessionedNotificationCenterNative();
            this.mSessionedNotificationCenter = sessionedNotificationCenterNative;
        }
        return sessionedNotificationCenterNative;
    }

    @Override // p000X.InterfaceC872544b
    public C41651s1 getSessionedNotificationCenterCallbackManager() {
        return (C41651s1) getNotificationCenterCallbackManager();
    }

    public native int getState();

    public native int hashCode();

    public native void injectNetworkSession(NetworkSession networkSession);

    public native void invalidate();

    public native boolean isValid();

    public native void setState(int i);
}
