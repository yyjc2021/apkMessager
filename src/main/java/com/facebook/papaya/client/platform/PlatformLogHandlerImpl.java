package com.facebook.papaya.client.platform;

import p000X.C20050pB;

/* loaded from: classes11.dex */
public final class PlatformLogHandlerImpl {
    static {
        C20050pB.loadLibrary("papaya");
    }

    public static native void nativeLog(int i, String str, String str2);
}
