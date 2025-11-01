package com.facebook.msys.mca;

import com.facebook.msys.mci.NotificationCenter;
import com.facebook.simplejni.NativeHolder;
import p000X.C1TH;
import p000X.C1VM;

/* loaded from: classes2.dex */
public class System {
    public static System sInstance;
    public final NativeHolder mNativeHolder;
    public final NotificationCenter mNotificationCenter;

    static {
        C1TH.A00();
    }

    public System() {
        NotificationCenter notificationCenterA00 = C1VM.A00();
        this.mNotificationCenter = notificationCenterA00;
        this.mNativeHolder = initNativeHolder(notificationCenterA00);
    }

    public static synchronized System getInstance() {
        System system;
        system = sInstance;
        if (system == null) {
            system = new System();
            sInstance = system;
        }
        return system;
    }

    public static native NativeHolder initNativeHolder(NotificationCenter notificationCenter);
}
