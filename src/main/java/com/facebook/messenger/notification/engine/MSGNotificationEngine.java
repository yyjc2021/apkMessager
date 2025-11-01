package com.facebook.messenger.notification.engine;

import com.facebook.simplejni.NativeHolder;
import java.util.Map;
import p000X.C157437a2;
import p000X.C94604bk;

/* loaded from: classes4.dex */
public abstract class MSGNotificationEngine {
    public static final C157437a2 Companion = new C157437a2();

    public class MSGNotificationEngineOpenPathIntegratorCallback {
        public void onNotification(MSGOpenPathRenderedNotification mSGOpenPathRenderedNotification) {
        }
    }

    static {
        C94604bk.A00();
    }

    public static final native NativeHolder initNativeHolder(MSGNotificationEngineValueProvider mSGNotificationEngineValueProvider);

    public final native void processOpenPathNotification(Map map, MSGNotificationEngineOpenPathIntegratorCallback mSGNotificationEngineOpenPathIntegratorCallback);
}
