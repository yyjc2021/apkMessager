package com.facebook.messenger.notification.engine;

import com.facebook.simplejni.NativeHolder;
import p000X.C24750yX;
import p000X.C94594bj;
import p000X.C94604bk;

/* loaded from: classes4.dex */
public final class MSGNotificationEngineValueProvider {
    public static final C94594bj Companion = new C94594bj();
    public final NativeHolder mNativeHolder = initNativeHolder();

    public interface ProviderGetterCallback {
        void getValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, NotificationEngineValueProviderGetterCompletionCallback notificationEngineValueProviderGetterCompletionCallback);
    }

    public interface ProviderSetterCallback {
        void setValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, Object obj, NotificationEngineValueProviderSetterCompletionCallback notificationEngineValueProviderSetterCompletionCallback);
    }

    static {
        C94604bk.A00();
    }

    private final native NativeHolder initNativeHolder();

    private final native void registerGetterNative(String str, NotificationEngineValueType notificationEngineValueType, ProviderGetterCallback providerGetterCallback);

    private final native void registerSetterNative(String str, NotificationEngineValueType notificationEngineValueType, ProviderSetterCallback providerSetterCallback);

    public final void registerGetter(String str, NotificationEngineValueType notificationEngineValueType, ProviderGetterCallback providerGetterCallback) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(notificationEngineValueType, 1);
        C24750yX.A0G(providerGetterCallback, 2);
        registerGetterNative(str, notificationEngineValueType, providerGetterCallback);
    }

    public final void registerSetter(String str, NotificationEngineValueType notificationEngineValueType, ProviderSetterCallback providerSetterCallback) {
        C24750yX.A0G(notificationEngineValueType, 1);
        registerSetterNative(str, notificationEngineValueType, providerSetterCallback);
    }
}
