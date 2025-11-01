package com.facebook.msys.mci;

import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import p000X.C18960nH;
import p000X.C30861Py;

/* loaded from: classes2.dex */
public class Log {
    public static boolean sRegistered;

    static {
        C30861Py.A00();
    }

    public static void log(int i, String str) {
        C18960nH.A01(i, DGWRegionHintManager.SERVICE_KEY_MSYS, str);
    }

    public static native void registerLoggerNative(int i, int i2, boolean z, int i3);

    public static native void setLogLevel(int i);
}
