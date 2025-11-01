package com.facebook.quicklog;

import p000X.C0L7;

/* loaded from: classes.dex */
public class QPLConfigurationNativeBridge {
    public static C0L7 mQPLConfiguration;

    public static long[] getMarkerConfigForNativeQPLOnly(int i) {
        long[] jArr = new long[2];
        C0L7 c0l7 = mQPLConfiguration;
        if (c0l7 != null) {
            long jBBe = c0l7.BBe(i);
            long jB0H = mQPLConfiguration.B0H(i);
            jArr[0] = jBBe;
            jArr[1] = jB0H;
        }
        return jArr;
    }

    public static void setQPLConfiguration(C0L7 c0l7) {
        mQPLConfiguration = c0l7;
    }
}
