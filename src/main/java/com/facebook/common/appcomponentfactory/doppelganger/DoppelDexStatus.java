package com.facebook.common.appcomponentfactory.doppelganger;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class DoppelDexStatus {
    public static long A00;
    public static Boolean A01 = false;

    public static void A00() {
        A00 = SystemClock.uptimeMillis();
        A01 = true;
    }
}
