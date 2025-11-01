package com.facebook.common.strictmode;

import android.os.Build;
import android.os.StrictMode;
import p000X.AbstractC57337Slb;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class StrictModeHelper$QStrictModeCompat {
    public final StrictMode.VmPolicy.Builder configureVmPolicy(AbstractC57337Slb abstractC57337Slb, StrictMode.VmPolicy.Builder builder) {
        C24750yX.A0M(abstractC57337Slb, "configuration");
        C24750yX.A0M(builder, "builder");
        if (abstractC57337Slb.A01()) {
            builder = builder.detectImplicitDirectBoot();
        }
        return abstractC57337Slb.A00() ? builder.detectCredentialProtectedWhileLocked() : builder;
    }

    public final boolean isCompatible() {
        return Build.VERSION.SDK_INT >= 29;
    }
}
