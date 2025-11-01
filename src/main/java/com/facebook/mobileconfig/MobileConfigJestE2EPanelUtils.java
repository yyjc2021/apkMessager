package com.facebook.mobileconfig;

import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MobileConfigJestE2EPanelUtils {
    static {
        C20050pB.loadLibrary("mobileconfig-jni");
    }

    public static native boolean getHasCompletedSchemaUpgrade();

    public static native boolean getHasEncounteredSchemaUpgradeFailure();
}
