package com.facebook.messenger.notification.engine;

import com.facebook.simplejni.NativeHolder;
import java.util.Map;
import p000X.C156217Uh;
import p000X.C94604bk;

/* loaded from: classes4.dex */
public final class MSGNotificationEngineContext {
    public static final C156217Uh Companion = new C156217Uh();
    public NativeHolder mNativeHolder;

    static {
        C94604bk.A00();
    }

    public MSGNotificationEngineContext(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    private final native Map getNotificationContextDictNative();

    public final Map getNotificationContextDict() {
        return getNotificationContextDictNative();
    }
}
