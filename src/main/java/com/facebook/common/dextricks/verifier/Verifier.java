package com.facebook.common.dextricks.verifier;

import android.util.Log;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class Verifier {
    public static boolean sDisabledRuntimeVerification;
    public static Boolean sHasNativeCode;
    public static boolean sTriedDisableRuntimeVerification;

    public static native boolean disableRuntimeVerificationWithInpainter();

    public static native boolean disableRuntimeVerification_6_0_1();

    public static native boolean disableRuntimeVerification_7_0_0();

    public static native boolean disableRuntimeVerification_7_1_2();

    public static native boolean disableRuntimeVerification_8_0_0();

    public static native boolean disableRuntimeVerification_8_1_0();

    public static native boolean disableRuntimeVerification_9_plus();

    public static synchronized void disableRuntimeVerification(boolean z) {
        boolean z2;
        Boolean boolValueOf = sHasNativeCode;
        if (boolValueOf == null) {
            try {
                C20050pB.loadLibrary("verifier");
                z2 = true;
            } catch (Throwable unused) {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
            sHasNativeCode = boolValueOf;
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (!sTriedDisableRuntimeVerification && zBooleanValue) {
            boolean zDisableRuntimeVerification_9_plus = disableRuntimeVerification_9_plus();
            sDisabledRuntimeVerification = zDisableRuntimeVerification_9_plus;
            if (!zDisableRuntimeVerification_9_plus && z) {
                forceDisableRuntimeVerificationWithInpainter();
            }
            sTriedDisableRuntimeVerification = true;
            if (!sDisabledRuntimeVerification) {
                Log.w("Verifier", "Could not disable RTV");
            }
        }
    }

    public static synchronized void forceDisableRuntimeVerificationWithInpainter() {
        if (!sDisabledRuntimeVerification) {
            sDisabledRuntimeVerification = disableRuntimeVerificationWithInpainter();
            sTriedDisableRuntimeVerification = true;
        }
    }
}
