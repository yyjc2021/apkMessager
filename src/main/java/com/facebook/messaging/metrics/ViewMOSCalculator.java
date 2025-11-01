package com.facebook.messaging.metrics;

import p000X.C20050pB;
import p000X.C40425JDu;

/* loaded from: classes8.dex */
public final class ViewMOSCalculator {
    public static final C40425JDu Companion = new C40425JDu();

    static {
        C20050pB.loadLibrary("viewmoscalculatorjni");
    }

    public static final native double calculateViewMOS(byte[] bArr, long j, int i, int i2, int i3, int i4, String str, boolean z);
}
