package com.facebook.common.strictmode;

import android.os.StrictMode;
import p000X.C24750yX;
import p000X.C77683jE;

/* loaded from: classes3.dex */
public final class StrictModeHelper$OreoStrictModeCompat {
    public static final StrictModeHelper$OreoStrictModeCompat A00 = new StrictModeHelper$OreoStrictModeCompat();

    public final StrictMode.ThreadPolicy.Builder configureThreadPolicy(C77683jE c77683jE, StrictMode.ThreadPolicy.Builder builder) {
        C24750yX.A0M(c77683jE, "configuration");
        C24750yX.A0M(builder, "builder");
        if (!c77683jE.A00()) {
            return builder;
        }
        StrictMode.ThreadPolicy.Builder builderDetectUnbufferedIo = builder.detectUnbufferedIo();
        C24750yX.A0L(builderDetectUnbufferedIo, "detectUnbufferedIo(...)");
        return builderDetectUnbufferedIo;
    }
}
