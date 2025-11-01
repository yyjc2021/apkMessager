package com.facebook.msys.mca;

import com.facebook.msys.mci.SessionedNotificationCenter;
import com.facebook.simplejni.NativeHolder;
import p000X.C41651s1;
import p000X.InterfaceC75893dr;
import p000X.InterfaceC872544b;

/* loaded from: classes2.dex */
public class StandaloneDatabaseHandle implements InterfaceC872544b {
    public final NativeHolder mNativeHolder;
    public InterfaceC75893dr mNotificationCenterCallbackManager;

    public StandaloneDatabaseHandle(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    private native SessionedNotificationCenter getSessionedNotificationCenterNative();

    public synchronized InterfaceC75893dr getNotificationCenterCallbackManager() {
        InterfaceC75893dr c41651s1;
        c41651s1 = this.mNotificationCenterCallbackManager;
        if (c41651s1 == null) {
            c41651s1 = new C41651s1(getSessionedNotificationCenterNative());
            this.mNotificationCenterCallbackManager = c41651s1;
        }
        return c41651s1;
    }

    @Override // p000X.InterfaceC872544b
    public C41651s1 getSessionedNotificationCenterCallbackManager() {
        return (C41651s1) getNotificationCenterCallbackManager();
    }
}
