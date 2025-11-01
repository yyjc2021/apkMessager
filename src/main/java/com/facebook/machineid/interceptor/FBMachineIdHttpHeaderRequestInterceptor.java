package com.facebook.machineid.interceptor;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.jni.HybridData;
import com.facebook.tigon.interceptors.RequestInterceptor;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import p000X.AbstractC18130li;
import p000X.C0RU;
import p000X.C16320gt;
import p000X.C16390h0;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C2mJ;

/* loaded from: classes2.dex */
public final class FBMachineIdHttpHeaderRequestInterceptor extends RequestInterceptor {
    public static final C2mJ Companion = new C2mJ();
    public static boolean isLibraryLoaded;

    static {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        if (C16320gt.A01(contextA00).AAG) {
            isLibraryLoaded = true;
            C20050pB.loadLibrary("machineidhttpheader");
        }
    }

    public FBMachineIdHttpHeaderRequestInterceptor() {
        start();
    }

    public static final native HybridData initHybrid(boolean z, FBMachineIdProvider fBMachineIdProvider, String[] strArr);

    public final void start() {
        if (!isLibraryLoaded) {
            this.disabled = true;
            return;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        String str = c16390h0A01.A2W;
        if (str != null) {
            this.mHybridData = initHybrid(c16390h0A01.A6z, new FBMachineIdProvider(), (String[]) AbstractC18130li.A0N(str, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0).toArray(new String[0]));
        } else {
            C16390h0.A00(str);
            throw C0RU.createAndThrow();
        }
    }
}
